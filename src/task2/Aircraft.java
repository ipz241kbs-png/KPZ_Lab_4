package task2;

public class Aircraft {
    private final String name;
    private CommandCentre centre;

    public Aircraft(String name) { this.name = name; }

    void setCentre(CommandCentre centre) { this.centre = centre; }
    public String getName() { return name; }

    public void land() { centre.requestLanding(this); }
    public void takeOff() { centre.requestTakeOff(this); }
}