package task2;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CommandCentre {
    private final List<Runway> runways;
    private final Map<Runway, Aircraft> busy = new HashMap<>();

    public CommandCentre(List<Runway> runways, List<Aircraft> aircrafts) {
        this.runways = runways;
        aircrafts.forEach(a -> a.setCentre(this));
    }

    public void requestLanding(Aircraft aircraft) {
        System.out.println("\nAircraft " + aircraft.getName() + " is landing.");
        if (busy.containsValue(aircraft)) {
            System.out.println("Aircraft is already on the ground.");
            return;
        }
        for (Runway runway : runways) {
            if (!busy.containsKey(runway)) {
                busy.put(runway, aircraft);
                System.out.println("Aircraft " + aircraft.getName() + " has landed.");
                runway.highlightRed();
                return;
            }
        }
        System.out.println("Could not land, the runway is busy.");
    }

    public void requestTakeOff(Aircraft aircraft) {
        System.out.println("\nAircraft " + aircraft.getName() + " is taking off.");
        for (Runway runway : runways) {
            if (busy.get(runway) == aircraft) {
                busy.remove(runway);
                runway.highlightGreen();
                System.out.println("Aircraft " + aircraft.getName() + " has took off.");
                return;
            }
        }
        System.out.println("Aircraft is not on a runway.");
    }
}