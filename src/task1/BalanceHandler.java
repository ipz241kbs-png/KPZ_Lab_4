package task1;

public class BalanceHandler extends SupportHandler {
    protected String question() { return "Ваше питання про баланс або тариф?"; }
    protected String answer() { return "Рівень 1: автоінформатор. Наберіть *101#."; }
}