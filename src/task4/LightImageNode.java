package task4;

import task3.LightNode;

import java.io.IOException;

public class LightImageNode extends LightNode {
    private final String href;
    private final ImageLoadingStrategy strategy;

    public LightImageNode(String href) {
        this.href = href;
        this.strategy = href.startsWith("http://") || href.startsWith("https://")
                ? new NetworkLoadingStrategy()
                : new FileLoadingStrategy();
    }

    public void load() {
        try {
            byte[] data = strategy.load(href);
            System.out.println("Отримано байтів: " + data.length);
        } catch (IOException e) {
            System.out.println("Не вдалося завантажити: " + e.getMessage());
        }
    }

    @Override
    public String outerHTML() {
        return "<img src=\"" + href + "\"/>";
    }
}