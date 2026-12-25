package task1;

public class InternetHandler extends SupportHandler {
    protected String question() { return "У вас проблема з інтернетом?"; }
    protected String answer() { return "Рівень 2: технічна підтримка інтернету."; }
}