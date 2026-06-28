public class NodeLogick {
    private static final int BLACK = -1;
    private static final int YELLOW = 0;
    private static final int GREEN = 1;

    //this thing help user to work with shitty, mesesdup tree
    Character [] greenmemory  = {' ',' ',' ',' ',' '};
    Character [] yellowmemory = {' ',' ',' ',' ',' '};
    Character [] blackmemory  = {' ',' ',' ',' ',' '};

    String lastGuss;

    public Node feedback(Node Tree, int[] feedback, String word)//here we go, it will be complicated
    {
        Node tree = Tree.copy();

        for(int i = 0; i<5; i++){
            if(feedback[i]==GREEN){
                tree = GREEN(tree, word.charAt(i), i);
                greenmemory[i] = word.charAt(i);
                yellowmemory[i] = ' ';

            }

            else if(feedback[i]==YELLOW){
                tree = YELLOW(tree, word.charAt(i), i);
                yellowmemory[i] = word.charAt(i);
            }

            else if(feedback[i]==BLACK){

                boolean exclude = false;

                for(int j = 0; j < 5; j++){
                    if(greenmemory[j] == feedback[i]){
                        exclude = true;
                        break;
                    }
                }

                if(exclude) {
                    for (int j = 0; j < 5; j++) {
                        if (greenmemory[j] != feedback[i]) {
                            tree = YELLOW(tree, word.charAt(i), j);
                        }
                    }



                }

                blackmemory[i] = word.charAt(i);
            }

        }


        for(int i = 0; i<5; i++)//main logic
        {

            for(int j = 0; j<5; j++)//main logic
            {
                if(blackmemory[i]==greenmemory[j]){
                    for(int d=0; d<5; d++){
                        if(greenmemory[d]==blackmemory[i]){
                            tree = YELLOW(tree, blackmemory[i], i);
                        }
                    }
                    blackmemory[i] = ' ';
                }

                if(blackmemory[i]==yellowmemory[j]){
                    tree = YELLOW(tree, blackmemory[i], i);
                    blackmemory[i] = ' ';
                }


            }

        }

        for(int i = 0; i<5; i++)//main logic
        {
            if (blackmemory[i] != ' ') {
                tree = BLACK(tree, blackmemory[i]);

                if (yellowmemory[i] == blackmemory[i]){
                    yellowmemory[i] = ' ';
                }
                blackmemory[i] = ' ';

            }
        }

        tree.CutBrokenBranches(0);


        return tree;
    }


    public String guess(Node Tree)//this is magic part, need to be made in valid way
    {
        Node tree = Tree.copy();
        Node guesstree = tree.copy();
        if(yellowmemory[0] != ' ' || yellowmemory[1] != ' '|| yellowmemory[2] != ' '|| yellowmemory[3] != ' '|| yellowmemory[4] != ' ') {

            int index = 0;

            
            while (true) {


                index++;
                guesstree.CutBrokenBranches(0);

                for (int x1 = 0; x1 < 5; x1++) {
                    for (int x2 = 0; x2 < 5; x2++) {
                        for (int x3 = 0; x3 < 5; x3++) {
                            for (int x4 = 0; x4 < 5; x4++) {
                                for (int x5 = 0; x5 < 5; x5++) {
                                    if (!(x1 == x2 || x1 == x3 || x1 == x4 || x1 == x5 || x2 == x3 || x2 == x4 || x2 == x5 || x3 == x4 || x3 == x5 || x4 == x5)) {
                                        boolean valid = true;

                                        if (yellowmemory[0] != ' ' && greenmemory[x1] == ' ') {
                                            guesstree.include(yellowmemory[0], x1);
                                        }
                                        if (yellowmemory[1] != ' ' && greenmemory[x2] == ' ') {
                                            guesstree.include(yellowmemory[1], x2);
                                        }
                                        if (yellowmemory[2] != ' ' && greenmemory[x3] == ' ') {
                                            guesstree.include(yellowmemory[2], x3);
                                        }
                                        if (yellowmemory[3] != ' ' && greenmemory[x4] == ' ') {
                                            guesstree.include(yellowmemory[3], x4);
                                        }
                                        if (yellowmemory[4] != ' ' && greenmemory[x5] == ' ') {
                                            guesstree.include(yellowmemory[4], x5);
                                        }


                                        if (guesstree.get().length() != 5) {
                                            valid = false;
                                        }

                                        if (valid) {
                                            guesstree.CutBrokenBranches(0);
                                            lastGuss = guesstree.get();

                                            valid = false;
                                            int counter = 0;
                                            int hits = 0;
                                            for (int i = 0; i < 5; i++) {
                                                Character c = yellowmemory[i];
                                                if (c != ' ') {
                                                    counter++;
                                                    for (int j = 0; j < 5; j++) {
                                                        if (lastGuss.charAt(j) == c) {
                                                            hits++;
                                                            break;
                                                        }
                                                    }
                                                }
                                            }


                                            if (hits == counter) {
                                                valid = true;
                                            }

                                            //System.out.println("valid: " + valid + ", hits: " + hits + ", counter: " + counter + ", x1: " + x1  + ", x2: " + x2 + ", x3: " + x3 + ", x4: " + x4 + ", x5: " + x5);

                                            if (valid) {
                                                Character boofer1 = new Character(yellowmemory[0]);
                                                Character boofer2 = new Character(yellowmemory[1]);
                                                Character boofer3 = new Character(yellowmemory[2]);
                                                Character boofer4 = new Character(yellowmemory[3]);
                                                Character boofer5 = new Character(yellowmemory[4]);


                                                yellowmemory[0] = ' ';
                                                yellowmemory[1] = ' ';
                                                yellowmemory[2] = ' ';
                                                yellowmemory[3] = ' ';
                                                yellowmemory[4] = ' ';


                                                yellowmemory[x1] = boofer1;
                                                yellowmemory[x2] = boofer2;
                                                yellowmemory[x3] = boofer3;
                                                yellowmemory[x4] = boofer4;
                                                yellowmemory[x5] = boofer5;


                                                return lastGuss;
                                            }
                                        }
                                        guesstree = tree.copy();
                                    }
                                }
                            }
                        }
                    }
                }




                try {
                    tree.exclude(tree.get().charAt(0), 0);
                    tree.CutBrokenBranches(0);

                } catch (Exception a) {

                    try {
                        tree = Tree.copy();
                        tree.exclude(tree.get().charAt(1), 1);
                        tree.CutBrokenBranches(0);

                    } catch (Exception b) {

                        try {
                            tree = Tree.copy();
                            tree.exclude(tree.get().charAt(2), 2);
                            tree.CutBrokenBranches(0);
                        } catch (Exception c) {

                            try {
                                tree = Tree.copy();
                                tree.exclude(tree.get().charAt(3), 3);
                                tree.CutBrokenBranches(0);

                            } catch (Exception d) {

                                try {
                                    tree = Tree.copy();
                                    tree.exclude(tree.get().charAt(4), 4);
                                    tree.CutBrokenBranches(0);

                                } catch (Exception e) {

                                    tree = Tree.copy();
                                    lastGuss = tree.get();
                                    if (lastGuss.isEmpty()) {

                                    } else {

                                    }
                                    return lastGuss;
                                }
                            }
                        }
                    }
                }

                if(index>200){
                    lastGuss = Tree.get();
                    return lastGuss;
                }




            }
        }


        lastGuss = OpGuess(Tree);
        return lastGuss;
    }

    public String OpGuess(Node Tree){
        Node tree = Tree.copy();
        Node guesstree = tree.copy();

        boolean passed = false;
        for(char c : yellowmemory){
            if(c != ' '){
                passed = true;
            }
        }

        while (!passed){

            String guess = guesstree.get();

            //repetitions excluder

            for(int i = 0; i < 5; i++){

                boolean inGreenMemory = false;
                char currentChar = guess.charAt(i);

                for (char ch : greenmemory){
                    if(currentChar == ch){
                        inGreenMemory = true;
                    }
                }

                if(currentChar != greenmemory[i] && inGreenMemory){

                    guesstree.exclude(currentChar, i);
                    guess = guesstree.get();

                    if(guess != ""){
                        tree = guesstree.copy();
                    }
                    guesstree = tree.copy();

                }

                for(int j = 0; j < 5; j++){

                    char otherChar = guess.charAt(j);
                    

                    if ( i != j && greenmemory[j] != otherChar && currentChar == otherChar){
                        guesstree.exclude(otherChar, j);

                        guess = guesstree.get();

                        if(guess != ""){
                            tree = guesstree.copy();
                        }

                        guesstree = tree.copy();
                    }
                }

            }




            passed = true;


        }




        return guesstree.get();

    }






    private Node GREEN(Node tree, char chr, int index){
        tree.include(chr, index);
        return tree;
    }

    private Node YELLOW(Node tree, char chr, int index){
        tree.exclude(chr, index);
        return tree;
    }

    private Node BLACK(Node tree, char chr){
        tree.exclude(chr);
        return tree;
    }

}
