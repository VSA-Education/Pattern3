//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class BadExample {
    public static void main(String[] args) throws InterruptedException {
        Button ok_button = new Button("OK");
        buttonProcessing(ok_button);

        ok_button.click();

        Thread.sleep(1000);

        ok_button.click();
    }

    public static void buttonProcessing(Button button){
        Thread thread = new Thread(()->{
           while (true){
               if(button.isPressed()){
                   //button.wait();
                   System.out.println("Кнопка "+button.getTitle()+" нажата!");
                   button.notify();
               }
           }
        });
        thread.start();
    }
}