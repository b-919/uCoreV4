package io.anuke.ucore.scene.ui.layout;

import com.badlogic.gdx.graphics.g2d.Batch;
import io.anuke.ucore.function.BooleanProvider;
import io.anuke.ucore.function.Consumer;
import io.anuke.ucore.scene.Action;
import io.anuke.ucore.scene.event.Touchable;

public class Collapser extends WidgetGroup{
    Table table;
    BooleanProvider collapsedFunc;
    private final CollapseAction collapseAction = new CollapseAction();
    boolean collapsed, autoAnimate, enforceMinSize;
    boolean actionRunning;
    float currentHeight;
    float seconds = 0.4f;

    public Collapser(Consumer<Table> cons, boolean collapsed){
        this(new Table(), collapsed);
        cons.accept(table);
    }

    public Collapser(Table table, boolean collapsed){
        this.table = table;
        this.collapsed = collapsed;
        setTransform(true);

        updateTouchable();
        addChild(table);
    }

    public Collapser setDuration(float seconds){
        this.seconds = seconds;
        return this;
    }

    public Collapser setCollapsed(BooleanProvider collapsed){
        this.collapsedFunc = collapsed;
        return this;
    }

    public Collapser setCollapsed(boolean autoAnimate, BooleanProvider collapsed){
        this.collapsedFunc = collapsed;
        this.autoAnimate = autoAnimate;
        return this;
    }

    public void toggle(){
        setCollapsed(!isCollapsed());
    }

    public void toggle(boolean animated){
        setCollapsed(!isCollapsed(), animated);
    }

    public void setCollapsed(boolean collapse, boolean withAnimation){
        this.collapsed = collapse;
        updateTouchable();

        if(table == null) return;

        actionRunning = true;

        if(withAnimation){
            if(collapseAction.getActor() == null){
                addAction(collapseAction);
            }
        }else{
            removeAction(collapseAction);

            if(collapse){
                currentHeight = 0f;
                collapsed = true;
            }else{
                currentHeight = table.getPrefHeight();
                collapsed = false;
            }

            actionRunning = false;
            invalidateHierarchy();
        }
    }

    public void setCollapsed(boolean collapse){
        setCollapsed(collapse, true);
    }

    public boolean isCollapsed(){
        return collapsed;
    }

    private void updateTouchable(){
        setTouchable(collapsed ? Touchable.disabled : Touchable.enabled);
    }

    public Collapser setEnforceMinSize(boolean enforceMinSize){
        this.enforceMinSize = enforceMinSize;
        return this;
    }

    @Override
    public void draw(Batch batch, float parentAlpha){
        if(currentHeight > 1f){
            batch.flush();
            if(clipBegin(getX(), getY(), getWidth(), currentHeight)){
                super.draw(batch, parentAlpha);
                batch.flush();
                clipEnd();
            }
        }
    }

    @Override
    public void act(float delta){
        super.act(delta);

        if(collapsedFunc != null){
            boolean col = collapsedFunc.get();
            if(col != collapsed){
                setCollapsed(col, autoAnimate);
            }
        }
    }

    @Override
    public void layout(){
        if(table == null) return;

        table.setBounds(0f, 0f, getWidth(), getHeight());

        if(!actionRunning){
            currentHeight = collapsed ? 0f : table.getPrefHeight();
        }
    }

    @Override
    public float getPrefWidth(){
        return table == null ? 0f : table.getPrefWidth();
    }

    @Override
    public float getPrefHeight(){
        if(table == null) return 0f;

        if(!actionRunning){
            return collapsed ? 0f : table.getPrefHeight();
        }

        return currentHeight;
    }

    public void setTable(Table table){
        this.table = table;
        clearChildren();
        addChild(table);
    }

    @Override
    public float getMinWidth(){
        return enforceMinSize ? super.getMinWidth() : 0f;
    }

    @Override
    public float getMinHeight(){
        return enforceMinSize ? super.getMinHeight() : 0f;
    }

    @Override
    protected void childrenChanged(){
        super.childrenChanged();
        if(getChildren().size > 1){
            throw new IllegalStateException("Only one actor can be added to Collapser");
        }
    }

    private class CollapseAction extends Action{
        @Override
        public boolean act(float delta){
            if(collapsed){
                currentHeight -= delta * table.getPrefHeight() / seconds;
                if(currentHeight <= 0f){
                    currentHeight = 0f;
                    actionRunning = false;
                }
            }else{
                currentHeight += delta * table.getPrefHeight() / seconds;
                if(currentHeight > table.getPrefHeight()){
                    currentHeight = table.getPrefHeight();
                    actionRunning = false;
                }
            }

            invalidateHierarchy();
            return !actionRunning;
        }
    }
}
