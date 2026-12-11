package io.anuke.ucore.scene.ui.layout;

import io.anuke.ucore.function.FloatProvider;
import io.anuke.ucore.scene.Element;

/** empty space whose size is computed from providers. */
public class Spacer extends Element{
    private final FloatProvider width, height;

    public Spacer(FloatProvider width, FloatProvider height){
        this.width = width;
        this.height = height;
    }

    public Spacer(float width, float height){
        this(() -> width, () -> height);
    }

    @Override
    public void act(float delta){
        super.act(delta);

        float w = getPrefWidth(), h = getPrefHeight();
        if(w != getWidth() || h != getHeight()){
            setSize(w, h);
            invalidateHierarchy();
        }
    }

    @Override
    public float getPrefWidth(){
        return Scl.scl(width.get());
    }

    @Override
    public float getPrefHeight(){
        return Scl.scl(height.get());
    }
}
