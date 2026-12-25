package task3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LightElementNode extends LightNode {
    private final String tag;
    private final List<LightNode> children = new ArrayList<>();
    private final Map<String, List<EventListener>> listeners = new HashMap<>();

    public LightElementNode(String tag) { this.tag = tag; }

    public String getTag() { return tag; }

    public LightElementNode add(LightNode child) {
        children.add(child);
        return this;
    }

    public void addEventListener(String eventType, EventListener listener) {
        listeners.computeIfAbsent(eventType, k -> new ArrayList<>()).add(listener);
    }

    public void removeEventListener(String eventType, EventListener listener) {
        listeners.getOrDefault(eventType, new ArrayList<>()).remove(listener);
    }

    public void dispatchEvent(String eventType) {
        System.out.println("\nПодія '" + eventType + "' на <" + tag + ">");
        List<EventListener> list = listeners.getOrDefault(eventType, List.of());
        if (list.isEmpty()) {
            System.out.println("Немає підписників");
        }
        for (EventListener listener : List.copyOf(list)) {
            listener.handle(eventType, this);
        }
    }

    @Override
    public String outerHTML() {
        StringBuilder sb = new StringBuilder("<" + tag + ">");
        for (LightNode child : children) sb.append(child.outerHTML());
        return sb.append("</").append(tag).append(">").toString();
    }
}