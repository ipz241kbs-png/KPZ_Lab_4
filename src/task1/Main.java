package task1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SupportHandler first = new BalanceHandler();
        first.setNext(new InternetHandler())
                .setNext(new CallsHandler())
                .setNext(new OperatorHandler());

        Scanner scanner = new Scanner(System.in);
        System.out.println("Вітаємо у службі підтримки!");

        while (!first.handle(scanner)) {
            System.out.println("\nНе вдалося підібрати рівень. Повторюємо меню.");
        }
        System.out.println("Дякуємо за звернення!");
    }
}