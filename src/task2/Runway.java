package task2;

import java.util.UUID;

public class Runway {
    private final UUID id = UUID.randomUUID();

    public void highlightRed() { System.out.println("Runway " + id + " is busy!"); }
    public void highlightGreen() { System.out.println("Runway " + id + " is free!"); }
}