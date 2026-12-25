package task4;

public class Main {
    public static void main(String[] args) {
        String[] sources = {
                "image.png",
                "https://www.google.com/favicon.ico"
        };

        for (String src : sources) {
            LightImageNode image = new LightImageNode(src);
            System.out.println("\n" + image.outerHTML());
            image.load();
        }
    }
}