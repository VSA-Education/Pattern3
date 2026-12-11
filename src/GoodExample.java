public class GoodExample {
    public static void main(String[] args) throws InterruptedException {
        Button ok = new Button("OK");
        ok.setHandler(new OkButtonHandler());
        ok.click();

        ok.setHandler(new ButtonHandle() {
            @Override
            public void handle(Button button) {
                button.setTitle("Cancel");
                System.out.println("Теперь кнопка изменила своё название");
            }
        });

        ok.click();
        ok.setHandler(button -> {
            button.setTitle("Exit");
            System.out.println("Выход из программы");
            System.exit(0);
        });

        ok.click();

        System.out.println("Программа работает");
    }

    public static class OkButtonHandler implements ButtonHandle{
        @Override
        public void handle(Button button) {
            System.out.println("Кнопка "+button.getTitle()+" нажата! Вы подтвердили списание" +
                    " всех средств с банковской карты.");
        }
    }
}
