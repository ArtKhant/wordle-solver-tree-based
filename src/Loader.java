import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Loader {

    private Node wordsTree;

    public void loadWords(String path) throws IOException {
        this.wordsTree = new Node();

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                this.wordsTree.insert(line);
            }
        }

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                this.wordsTree.insert(line);
            }
        }
    }

    public Node getWordsTree(){
        return wordsTree;
    }
}
