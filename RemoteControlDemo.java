package Main;
interface Command{
    void execute();
}

class Light {

    public void on() {
        System.out.println("Light is ON");
    }

    public void off() {
        System.out.println("Light is OFF");
    }
}

class Television {

    public void on() {
        System.out.println("Television is ON");
    }

    public void off() {
        System.out.println("Television is OFF");
    }
}

class LightOnCommand implements Command{

    private Light light;

    public LightOnCommand(Light light) {
        this.light = light;
    }

    public void execute() {
        light.on();
    }
}

class LightOffCommand implements Command {

    private Light light;

    public LightOffCommand(Light light) {
        this.light = light;
    }

    public void execute() {
        light.off();
    }
}

class TVOnCommand implements Command {

    private Television tv;

    public TVOnCommand(Television tv) {
        this.tv = tv;
    }

    public void execute() {
        tv.on();
    }
}

class RemoteControl {

    private Command command;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void pressButton() {

        if (command != null) {
            command.execute();
        } else {
            System.out.println("No command assigned.");
        }
    }
}

public class RemoteControlDemo {

    public static void main(String[] args) {

        Light light = new Light();

        Television tv = new Television();

        RemoteControl remote = new RemoteControl();

        remote.setCommand(
            new LightOnCommand(light)
        );

        remote.pressButton();

        remote.setCommand(
            new TVOnCommand(tv)
        );

        remote.pressButton();

        remote.setCommand(
            new LightOffCommand(light)
        );

        remote.pressButton();
    }
}