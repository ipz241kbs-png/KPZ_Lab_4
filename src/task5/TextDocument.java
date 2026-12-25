package task5;

public class TextDocument {
    private String content = "";

    public void append(String text) { content += text; }

    public String getContent() { return content; }

    public Snapshot save() { return new Snapshot(content); }

    public void restore(Snapshot snapshot) { content = snapshot.content; }

    // Мементо: вміст доступний лише документу
    public static final class Snapshot {
        private final String content;

        private Snapshot(String content) { this.content = content; }
    }
}