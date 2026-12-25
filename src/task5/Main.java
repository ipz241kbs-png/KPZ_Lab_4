package task5;

public class Main {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();

        editor.type("Привіт");
        editor.save();

        editor.type(", світ");
        editor.save();

        editor.type("! Зайвий текст");
        editor.print();

        editor.undo();
        editor.print();      // Привіт, світ

        editor.undo();
        editor.print();      // Привіт

        editor.undo();       // історія порожня
    }
}