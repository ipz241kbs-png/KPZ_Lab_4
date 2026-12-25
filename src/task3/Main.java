package task3;

public class Main {
    public static void main(String[] args) {
        LightElementNode button = new LightElementNode("button")
                .add(new LightTextNode("Натисни мене"));
        System.out.println(button.outerHTML());

        EventListener onClick = (type, target) ->
                System.out.println("Кнопку натиснуто!");
        EventListener logger = (type, target) ->
                System.out.println("Лог: " + type + " -> " + target.getTag());

        button.addEventListener("click", onClick);
        button.addEventListener("click", logger);
        button.addEventListener("mouseover", logger);

        button.dispatchEvent("click");          // два слухачі
        button.dispatchEvent("mouseover");      // один слухач

        button.removeEventListener("click", onClick);
        button.dispatchEvent("click");          // залишився лише logger
        button.dispatchEvent("keydown");        // підписників немає
    }
}