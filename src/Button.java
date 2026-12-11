public class Button {
    private String title;
    private boolean pressed = false;
    private ButtonHandle handler;

    public Button(String title) {
        this.title = title;
    }

    public void click() throws InterruptedException {
        press();
        handler.handle(this);
        release();
    }

    public void press(){
        pressed = true;
    }

    public void release(){
        pressed = false;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isPressed() {
        return pressed;
    }

    public ButtonHandle getHandler() {
        return handler;
    }

    public void setHandler(ButtonHandle handler) {
        this.handler = handler;
    }
}
