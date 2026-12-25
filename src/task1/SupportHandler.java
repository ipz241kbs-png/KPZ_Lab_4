package task1;

import java.util.Scanner;

public abstract class SupportHandler {
    private SupportHandler next;

    public SupportHandler setNext(SupportHandler next) {
        this.next = next;
        return next;
    }

    public boolean handle(Scanner scanner) {
        System.out.println("\n" + question() + " (1 - так, 2 - ні)");
        if (readChoice(scanner) == 1) {
            System.out.println(answer());
            return true;
        }
        return next != null && next.handle(scanner);
    }

    private int readChoice(Scanner scanner) {
        while (true) {
            String input = scanner.nextLine().trim();
            if (input.equals("1")) return 1;
            if (input.equals("2")) return 2;
            System.out.println("Введіть 1 або 2");
        }
    }

    protected abstract String question();
    protected abstract String answer();
}