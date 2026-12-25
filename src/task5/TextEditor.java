package task5;

import java.util.ArrayDeque;
import java.util.Deque;

public class TextEditor {
    private final TextDocument document = new TextDocument();
    private final Deque<TextDocument.Snapshot> history = new ArrayDeque<>();

    public void type(String text) { document.append(text); }

    public void save() {
        history.push(document.save());
        System.out.println("Збережено");
    }

    public void undo() {
        if (history.isEmpty()) {
            System.out.println("Немає що скасовувати");
            return;
        }
        document.restore(history.pop());
        System.out.println("Скасовано");
    }

    public void print() {
        System.out.println("Текст: \"" + document.getContent() + "\"");
    }
}