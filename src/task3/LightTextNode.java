package task3;

public class LightTextNode extends LightNode {
    private final String text;

    public LightTextNode(String text) { this.text = text; }

    @Override
    public String outerHTML() { return text; }
}