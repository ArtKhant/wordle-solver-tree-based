import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

public class Tester {

    Random random = new Random();

    Loader loader = new Loader();

    private ArrayList<String> words;

    public Tester() {

    }



    public void loadWords(String path) throws IOException {
        this.words = new ArrayList<String>();

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                if(line.charAt(0)!='l') {
                    this.words.add(line);
                }
            }
        }

    }

    public void TEST(int tests) throws IOException {

        int ToatlSteps = 0;
        int LongestGuess = 0;
        String LongWord = "";

        String feedback = "";
        String suggest;

        FeedBack Feedback = new FeedBack();
        loader.loadWords("B:\\Java\\wordle_solver\\src\\words.txt");

        int errors = 0;
        String errorLog = "";
        for(int i =0; i< tests; i++) {

            Node TREE = loader.getWordsTree().copy();
            NodeLogick NLogick = new NodeLogick();

            String word = ChooseWord();
            //word = "polls";
            int step = 0;

            //TREE.insert("polls");
            //TREE.exclude('l',0);

            //suggest = "crane";
            try {


                do {
                    suggest = NLogick.OpGuess(TREE);
                    //suggest = TREE.get();
                    feedback = FeedBack(suggest, word);
                    TREE = NLogick.feedback(TREE, Feedback.getFeedback(feedback), suggest);

                    step++;


                    System.out.println(feedback);
                } while (!suggest.equals(word));

                ToatlSteps += step;
                if (step > LongestGuess) {
                    LongestGuess = step;
                    LongWord = word;
                }
            } catch (Exception e) {
                errors++;
                errorLog += (feedback + "\n");
                errorLog += (word + "\n");
            }
            OutputData(ToatlSteps/(i+1) , LongestGuess, i+1, errors, LongWord);

        }

        System.out.println("=============ERROR LOG===============");
        System.out.println(errorLog);
        System.out.println("=============ERROR LOG===============");

    }

    public String ChooseWord(){
        return words.get(random.nextInt(words.size()));
    }

    private String FeedBack(String guessedWord, String targetWord){

        char[] wordmemory = new char[5];
        boolean[] letterUsed = new boolean[5];

        // Initial feedback array with default values
        for (int i = 0; i < 5; i++) {
            wordmemory[i] = 'B'; // Default to black
        }
        // Check for correct positions first
        for (int i = 0; i < 5; i++) {
            if (guessedWord.charAt(i) == targetWord.charAt(i)) {
                wordmemory[i] = 'G'; // Correct position
                letterUsed[i] = true;
            }
        }

        // Check for correct letters in the wrong positions
        for (int i = 0; i < 5; i++) {
            if (wordmemory[i] == 'G') continue; // Skip already matched letters

            for (int j = 0; j < 5; j++) {
                if (!letterUsed[j] && guessedWord.charAt(i) == targetWord.charAt(j)) {
                    wordmemory[i] = 'Y'; // Correct letter, wrong position
                    letterUsed[j] = true;
                    break;
                }
            }
        }

        String feedback = "";
        for(int i = 0; i<5; i++){
            feedback += wordmemory[i];
        }
        return  feedback;
    }

    private void OutputData(int steps, int longest, int i, int errors, String LongWord){
        System.out.flush();
        System.out.println("   "+"test number: "+ i);
        System.out.println("========================================");
        System.out.println("   "+"avarage guess steps: "+ steps);
        System.out.println("========================================");
        System.out.println("========================================");
        System.out.println("   "+"longest attept: "+ longest);
        System.out.println("========================================");
        System.out.println("========================================");
        System.out.println("   "+"longest attept word: " + LongWord);
        System.out.println("========================================");
        System.out.println("========================================");
        System.out.println("   "+"errors: "+ errors);

    }

}
