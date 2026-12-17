import java.io.FileNotFoundException;
import java.io.IOException;

class FileProcessor {
    void process(String filename) throws IOException {
        System.out.println("Processing file: " + filename);
    }

    void process(String filename, String mode) throws IOException {
        System.out.println("Processing file: " + filename + " in mode: " + mode);
    }
}

class TextProcessor extends FileProcessor {
    @Override
    void process(String filename) throws FileNotFoundException {
        if (filename == null || filename.isEmpty()) {
            throw new FileNotFoundException("Text file not found");
        }
        System.out.println("TextProcessor reading: " + filename);
    }
}

class ImageProcessor extends FileProcessor {
    @Override
    void process(String filename) {
        System.out.println("ImageProcessor rendering without checked exceptions: " + filename);
    }
}

public class Problem09 {
    public static void main(String[] args) {
        FileProcessor[] processors = {
            new TextProcessor(),
            new ImageProcessor()
        };

        for (FileProcessor fp : processors) {
            try {
                fp.process("data.dat");
            } catch (IOException e) {
                System.out.println("Caught IOException: " + e.getMessage());
            }
        }

        try {
            processors[0].process("");
        } catch (IOException e) {
            System.out.println("Caught Error: " + e.getMessage());
        }
    }
}
