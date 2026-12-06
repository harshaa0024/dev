package Main;
interface Command {
    void execute();
    void undo();
}

class CeilingFan {

    private int speed = 0;

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {

        this.speed = speed;

        String[] speeds = {
            "OFF", "LOW", "MEDIUM", "HIGH"
        };

        System.out.println(
            "Ceiling Fan Speed: " + speeds[speed]
        );
    }
}

class FanSpeedCommand implements Command {

    private CeilingFan fan;
    private int newSpeed;
    private int previousSpeed;

    public FanSpeedCommand(
            CeilingFan fan, int newSpeed) {

        this.fan = fan;
        this.newSpeed = newSpeed;
    }

    @Override
    public void execute() {

        previousSpeed = fan.getSpeed();

        fan.setSpeed(newSpeed);
    }

    @Override
    public void undo() {

        fan.setSpeed(previousSpeed);
    }
}

class RemoteControl {

    private Command lastCommand;

    public void pressButton(Command command) {

        command.execute();

        lastCommand = command;
    }

    public void undoButton() {

        if (lastCommand != null) {

            lastCommand.undo();

            lastCommand = null;

        } else {

            System.out.println("Nothing to undo.");
        }
    }
}

public class CeilingFanUndoDemo {

    public static void main(String[] args) {

        CeilingFan fan = new CeilingFan();

        RemoteControl remote = new RemoteControl();

        remote.pressButton(
            new FanSpeedCommand(fan, 1)
        );

        remote.pressButton(
            new FanSpeedCommand(fan, 3)
        );

        remote.undoButton();
    }
}
