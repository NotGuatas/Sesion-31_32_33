package isp;

interface Switchable {
    void turnOn();
    void turnOff();
}

interface Chargeable {
    void charge();
}

class Phone implements Switchable, Chargeable {
    @Override
    public void turnOn() {
        System.out.println("Phone is turning on.");
    }

    @Override
    public void turnOff() {
        System.out.println("Phone is turning off.");
    }

    @Override
    public void charge() {
        System.out.println("Phone is charging.");
    }
}

class DisposableCamera implements Switchable {
    @Override
    public void turnOn() {
        System.out.println("Disposable camera is turning on.");
    }

    @Override
    public void turnOff() {
        System.out.println("Disposable camera is turning off.");
    }
}

public class Main {
    public static void main(String[] args) {
        Phone phone = new Phone();
        DisposableCamera camera = new DisposableCamera();

        phone.turnOn();
        phone.charge();
        phone.turnOff();

        camera.turnOn();
        camera.turnOff();
    }
}