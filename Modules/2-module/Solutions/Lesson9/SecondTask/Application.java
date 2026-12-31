package Lesson9.SecondTask;

public class Application {

    private static Application instance;

    private Application() {
    }

    public static Application getInstance() {
        if (instance == null) {
            instance = new Application();
        }

        return instance;
    }

    public void run() {

        var phone1 = new Phone("My Phone", Model.PHONE, 128);
        var phone2 = new Phone("Galaxy", Model.SAMSUNG, 256);
        var phone3 = new Phone("Note", Model.REDMI, 512);

        System.out.println(phone1);
        System.out.println(phone2);
        System.out.println(phone3);
    }
}
