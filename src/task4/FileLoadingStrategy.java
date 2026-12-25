package task4;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileLoadingStrategy implements ImageLoadingStrategy {
    public byte[] load(String href) throws IOException {
        System.out.println("Завантаження з файлової системи: " + href);
        return Files.readAllBytes(Path.of(href));
    }
}