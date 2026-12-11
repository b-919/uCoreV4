package io.anuke.ucore.scene.utils;

import com.badlogic.gdx.graphics.Color;
import io.anuke.ucore.function.BooleanConsumer;
import io.anuke.ucore.function.Consumer;
import io.anuke.ucore.scene.style.Drawable;
import io.anuke.ucore.scene.ui.CheckBox;
import io.anuke.ucore.scene.ui.ImageButton;
import io.anuke.ucore.scene.ui.ImageButton.ImageButtonStyle;
import io.anuke.ucore.scene.ui.TextButton;
import io.anuke.ucore.scene.ui.TextButton.TextButtonStyle;
import io.anuke.ucore.scene.ui.TextField;

public class Elem{

    public static CheckBox newCheck(String text, BooleanConsumer listener){
        return Elements.newCheck(text, listener);
    }

    public static TextButton newButton(String text, Runnable listener){
        return Elements.newButton(text, listener);
    }

    public static TextButton newButton(String text, TextButtonStyle style, Runnable listener){
        TextButton button = new TextButton(text, style);
        if(listener != null) button.changed(listener);
        return button;
    }

    public static ImageButton newImageButton(Drawable icon, Runnable listener){
        ImageButton button = new ImageButton(icon);
        if(listener != null) button.changed(listener);
        return button;
    }

    public static ImageButton newImageButton(Drawable icon, float size, Runnable listener){
        ImageButton button = new ImageButton(icon);
        button.resizeImage(size);
        if(listener != null) button.changed(listener);
        return button;
    }

    public static ImageButton newImageButton(ImageButtonStyle style, Drawable icon, float size, Runnable listener){
        ImageButton button = new ImageButton(style);
        button.getImage().setDrawable(icon);
        button.resizeImage(size);
        if(listener != null) button.changed(listener);
        return button;
    }

    public static ImageButton newImageButton(Drawable icon, float size, Color color, Runnable listener){
        ImageButton button = new ImageButton(icon);
        button.resizeImage(size);
        button.getImage().setColor(color);
        if(listener != null) button.changed(listener);
        return button;
    }

    public static TextField newField(String text, Consumer<String> listener){
        return Elements.newField(text, listener);
    }
}
