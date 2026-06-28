import com.sun.source.tree.Tree;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        //ini all this, yeah

        Node tree = new Node(); // let's use a sledgehammer to crack a nut, because we can (bu füzeyle kuş vurmak) lol
        Loader loader = new Loader();
        FeedBack feedback = new FeedBack();

        Scanner scanner = new Scanner(System.in);

        Tester tester = new Tester();

        //tester.loadWords("B:\\Java\\wordle_solver\\src\\words.txt");




        //load words in tree
        loader.loadWords("B:\\Java\\wordle_solver\\src\\words.txt");



        //tester.TEST(1000); //benchmark

        while (true) {
            System.out.println("====================                         ");
            System.out.println("= NODE TREE ACTIVE =                         ");
            System.out.println("= ~~~~~~~~~~~~~~~~ =   0 0   0 0    0 0   0 0");
            System.out.println("=  WORDLE SOLVER   =    0     0      0     0 ");
            System.out.println("=      READY       =       0            0    ");
            System.out.println("====================              0          ");
            System.out.println("=       V 1        =                         ");
            System.out.println("=                  =                         ");
            System.out.println("====================                         ");

            NodeLogick NLogick = new NodeLogick();
            tree = loader.getWordsTree().copy();
            String suggest = "trace"; // best start check Andrew Steele vid (The best Wordle strategy - according to science)


            while (true) {

                //suggest = NLogick.guess(tree);
                System.out.println(suggest);

                //System.out.println(tree.find("squab"));
                String reply = scanner.nextLine();

                if (reply.length()!=5){
                    System.out.println("check your inputs, your feedback isn't 5 leters long");
                    break;
                }


                tree = NLogick.feedback(tree, feedback.getFeedback(reply), suggest).copy();

                if (reply.equals("ggggg")){
                    System.out.println("DONE");
                    break;
                }

                suggest = NLogick.guess(tree);
                //suggest = NLogick.OpGuess(tree);

                if(suggest.length()!=5){
                    System.out.println("ERROR -> check your inputs, you had crossed out one of valid letters in your word...");
                    break;
                }
            }
        }
    }
}