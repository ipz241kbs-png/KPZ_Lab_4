package task4;

import java.io.IOException;

public interface ImageLoadingStrategy {
    byte[] load(String href) throws IOException;
}