package task2;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Aircraft boeing = new Aircraft("Boeing");
        Aircraft airbus = new Aircraft("Airbus");
        Aircraft antonov = new Aircraft("Antonov");

        new CommandCentre(
                List.of(new Runway(), new Runway()),
                List.of(boeing, airbus, antonov));

        boeing.land();
        airbus.land();
        antonov.land();
        boeing.takeOff();
        antonov.land();
    }
}