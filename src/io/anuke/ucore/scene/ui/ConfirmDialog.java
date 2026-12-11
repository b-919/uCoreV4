package io.anuke.ucore.scene.ui;

public class ConfirmDialog extends Dialog{
    Runnable confirm;

    public ConfirmDialog(String title, String text, Runnable confirm){
        super(title, "dialog");
        this.confirm = confirm;
        content().add(text);
        buttons().button("Ok", () -> {
            confirm.run();
            hide();
        });
        buttons().button("Cancel", this::hide);
    }

}
