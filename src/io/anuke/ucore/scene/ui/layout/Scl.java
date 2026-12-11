package io.anuke.ucore.scene.ui.layout;

/** UI scale helper; delegates to {@link Unit#dp}. */
public class Scl{

    public static void setProduct(float product){
        Unit.dp.product = product;
        Unit.dp.reset();
    }

    public static void setAddition(float addition){
        Unit.dp.addition = addition;
        Unit.dp.reset();
    }

    public static float scl(){
        return Unit.dp.scl(1f);
    }

    public static float scl(float amount){
        return Unit.dp.scl(amount);
    }
}
