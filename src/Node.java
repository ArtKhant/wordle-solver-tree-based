import java.util.Random;

public class Node {
    //this is node, it has alot of logick, thats all,
    Node Node_A = null;
    Node Node_B = null;
    Node Node_C = null;
    Node Node_D = null;
    Node Node_E = null;
    Node Node_F = null;
    Node Node_G = null;
    Node Node_H = null;
    Node Node_I = null;
    Node Node_J = null;
    Node Node_K = null;
    Node Node_L = null;
    Node Node_M = null;
    Node Node_N = null;
    Node Node_O = null;
    Node Node_P = null;
    Node Node_Q = null;
    Node Node_R = null;
    Node Node_S = null;
    Node Node_T = null;
    Node Node_U = null;
    Node Node_V = null;
    Node Node_W = null;
    Node Node_X = null;
    Node Node_Y = null;
    Node Node_Z = null;

    Boolean end = false;



    public void insert(String Word){
        //System.out.println(Word);

        if(Word.length() == 0){
            return;
        }

        if (Word.length() == 1){
            end = true;
        }

        switch (Word.charAt(0)){
            case 'a':
                if (Node_A == null) {
                    Node_A = new Node();
                }
                Node_A.insert(Word.substring(1, Word.length()));
                return;
                 
            case 'b':
                if (Node_B == null) {
                    Node_B = new Node();
                }
                Node_B.insert(Word.substring(1, Word.length()));
                return;
                 
            case 'c':
                if (Node_C == null) {
                    Node_C = new Node();
                }
                Node_C.insert(Word.substring(1, Word.length()));
                return;
                 
            case 'd':
                if (Node_D == null) {
                    Node_D = new Node();
                }
                Node_D.insert(Word.substring(1, Word.length()));
                return;
                 
            case 'e':
                if (Node_E == null) {
                    Node_E = new Node();
                }
                Node_E.insert(Word.substring(1, Word.length()));
                return;
                 
            case 'f':
                if (Node_F == null) {
                    Node_F = new Node();
                }
                Node_F.insert(Word.substring(1, Word.length()));
                return;
                 
            case 'g':
                if (Node_G == null) {
                    Node_G = new Node();
                }
                Node_G.insert(Word.substring(1, Word.length()));
                return;
                 
            case 'h':
                if (Node_H == null) {
                    Node_H = new Node();
                }
                Node_H.insert(Word.substring(1, Word.length()));
                return;
                 
            case 'i':
                if (Node_I == null) {
                    Node_I = new Node();
                }
                Node_I.insert(Word.substring(1, Word.length()));
                return;
                 
            case 'j':
                if (Node_J == null) {
                    Node_J = new Node();
                }
                Node_J.insert(Word.substring(1, Word.length()));
                return;
                 
            case 'k':
                if (Node_K == null) {
                    Node_K = new Node();
                }
                Node_K.insert(Word.substring(1, Word.length()));
                return;
                 
            case 'l':
                if (Node_L == null) {
                    Node_L = new Node();
                }
                Node_L.insert(Word.substring(1, Word.length()));
                return;
                 
            case 'm':
                if (Node_M == null) {
                    Node_M = new Node();
                }
                Node_M.insert(Word.substring(1, Word.length()));
                return;
                 
            case 'n':
                if (Node_N == null) {
                    Node_N = new Node();
                }
                Node_N.insert(Word.substring(1, Word.length()));
                return;
                 
            case 'o':
                if (Node_O == null) {
                    Node_O = new Node();
                }
                Node_O.insert(Word.substring(1, Word.length()));
                return;
                 
            case 'p':
                if (Node_P == null) {
                    Node_P = new Node();
                }
                Node_P.insert(Word.substring(1, Word.length()));
                return;
                 
            case 'q':
                if (Node_Q == null) {
                    Node_Q = new Node();
                }
                Node_Q.insert(Word.substring(1, Word.length()));
                return;
                 
            case 'r':
                if (Node_R == null) {
                    Node_R = new Node();
                }
                Node_R.insert(Word.substring(1, Word.length()));
                return;
                 
            case 's':
                if (Node_S == null) {
                    Node_S = new Node();
                }
                Node_S.insert(Word.substring(1, Word.length()));
                return;
                 
            case 't':
                if (Node_T == null) {
                    Node_T = new Node();
                }
                Node_T.insert(Word.substring(1, Word.length()));
                return;
                 
            case 'u':
                if (Node_U == null) {
                    Node_U = new Node();
                }
                Node_U.insert(Word.substring(1, Word.length()));
                return;
                 
            case 'v':
                if (Node_V == null) {
                    Node_V = new Node();
                }
                Node_V.insert(Word.substring(1, Word.length()));
                return;
                 
            case 'w':
                if (Node_W == null) {
                    Node_W = new Node();
                }
                Node_W.insert(Word.substring(1, Word.length()));
                return;
                 
            case 'x':
                if (Node_X == null) {
                    Node_X = new Node();
                }
                Node_X.insert(Word.substring(1, Word.length()));
                return;
                 
            case 'y':
                if (Node_Y == null) {
                    Node_Y = new Node();
                }
                Node_Y.insert(Word.substring(1, Word.length()));
                return;
                 
            case 'z':
                if (Node_Z == null) {
                    Node_Z = new Node();
                }
                Node_Z.insert(Word.substring(1, Word.length()));
                return;
            default :
                return;
        }
    }

    public boolean find(String Word){

        if (Word.length() == 0) //"" - end of word, ON = true wow thre's node, so there is word, cool, me return true
        {
            return true;
        }

        switch (Word.charAt(0)){
            // no node - no word, me return false
            // node - word, me return the return of ret....
            case 'a':
                if (Node_A == null) {
                    return false;
                }
                return Node_A.find(Word.substring(1, Word.length()));
            case 'b':
                if (Node_B == null) {
                    return false;
                }
                return Node_B.find(Word.substring(1, Word.length()));
            case 'c':
                if (Node_C == null) {
                    return false;
                }
                return Node_C.find(Word.substring(1, Word.length()));
            case 'd':
                if (Node_D == null) {
                    return false;
                }
                return Node_D.find(Word.substring(1, Word.length()));
            case 'e':
                if (Node_E == null) {
                    return false;
                }
                return Node_E.find(Word.substring(1, Word.length()));
            case 'f':
                if (Node_F == null) {
                    return false;
                }
                return Node_F.find(Word.substring(1, Word.length()));
            case 'g':
                if (Node_G == null) {
                    return false;
                }
                return Node_G.find(Word.substring(1, Word.length()));
            case 'h':
                if (Node_H == null) {
                    return false;
                }
                return Node_H.find(Word.substring(1, Word.length()));
            case 'i':
                if (Node_I == null) {
                    return false;
                }
                return Node_I.find(Word.substring(1, Word.length()));
            case 'j':
                if (Node_J == null) {
                    return false;
                }
                return Node_J.find(Word.substring(1, Word.length()));
            case 'k':
                if (Node_K == null) {
                    return false;
                }
                return Node_K.find(Word.substring(1, Word.length()));
            case 'l':
                if (Node_L == null) {
                    return false;
                }
                return Node_L.find(Word.substring(1, Word.length()));
            case 'm':
                if (Node_M == null) {
                    return false;
                }
                return Node_M.find(Word.substring(1, Word.length()));
            case 'n':
                if (Node_N == null) {
                    return false;
                }
                return Node_N.find(Word.substring(1, Word.length()));
            case 'o':
                if (Node_O == null) {
                    return false;
                }
                return Node_O.find(Word.substring(1, Word.length()));
            case 'p':
                if (Node_P == null) {
                    return false;
                }
                return Node_P.find(Word.substring(1, Word.length()));
            case 'q':
                if (Node_Q == null) {
                    return false;
                }
                return Node_Q.find(Word.substring(1, Word.length()));
            case 'r':
                if (Node_R == null) {
                    return false;
                }
                return Node_R.find(Word.substring(1, Word.length()));
            case 's':
                if (Node_S == null) {
                    return false;
                }
                return Node_S.find(Word.substring(1, Word.length()));
            case 't':
                if (Node_T == null) {
                    return false;
                }
                return Node_T.find(Word.substring(1, Word.length()));
            case 'u':
                if (Node_U == null) {
                    return false;
                }
                return Node_U.find(Word.substring(1, Word.length()));
            case 'v':
                if (Node_V == null) {
                    return false;
                }
                return Node_V.find(Word.substring(1, Word.length()));
            case 'w':
                if (Node_W == null) {
                    return false;
                }
                return Node_W.find(Word.substring(1, Word.length()));
            case 'x':
                if (Node_X == null) {
                    return false;
                }
                return Node_X.find(Word.substring(1, Word.length()));
            case 'y':
                if (Node_Y == null) {
                    return false;
                }
                return Node_Y.find(Word.substring(1, Word.length()));
            case 'z':
                if (Node_Z == null) {
                    return false;
                }
                return Node_Z.find(Word.substring(1, Word.length()));
            default:
                return false;
        }
    }

    public void exclude(char chr, int layer)//for yellow
    {
        exclude(chr, layer, 0);
    }


    public void exclude(char chr)// for black
    {

        //System.out.println(currentlayer);

        if (Node_A != null && chr == 'a') Node_A = null;
        else if (Node_B != null && chr == 'b') Node_B = null;
        else if (Node_C != null && chr == 'c') Node_C = null;
        else if (Node_D != null && chr == 'd') Node_D = null;
        else if (Node_E != null && chr == 'e') Node_E = null;
        else if (Node_F != null && chr == 'f') Node_F = null;
        else if (Node_G != null && chr == 'g') Node_G = null;
        else if (Node_H != null && chr == 'h') Node_H = null;
        else if (Node_I != null && chr == 'i') Node_I = null;
        else if (Node_J != null && chr == 'j') Node_J = null;
        else if (Node_K != null && chr == 'k') Node_K = null;
        else if (Node_L != null && chr == 'l') Node_L = null;
        else if (Node_M != null && chr == 'm') Node_M = null;
        else if (Node_N != null && chr == 'n') Node_N = null;
        else if (Node_O != null && chr == 'o') Node_O = null;
        else if (Node_P != null && chr == 'p') Node_P = null;
        else if (Node_Q != null && chr == 'q') Node_Q = null;
        else if (Node_R != null && chr == 'r') Node_R = null;
        else if (Node_S != null && chr == 's') Node_S = null;
        else if (Node_T != null && chr == 't') Node_T = null;
        else if (Node_U != null && chr == 'u') Node_U = null;
        else if (Node_V != null && chr == 'v') Node_V = null;
        else if (Node_W != null && chr == 'w') Node_W = null;
        else if (Node_X != null && chr == 'x') Node_X = null;
        else if (Node_Y != null && chr == 'y') Node_Y = null;
        else if (Node_Z != null && chr == 'z') Node_Z = null;


        if (Node_A != null) Node_A.exclude(chr);
        if (Node_B != null) Node_B.exclude(chr);
        if (Node_C != null) Node_C.exclude(chr);
        if (Node_D != null) Node_D.exclude(chr);
        if (Node_E != null) Node_E.exclude(chr);
        if (Node_F != null) Node_F.exclude(chr);
        if (Node_G != null) Node_G.exclude(chr);
        if (Node_H != null) Node_H.exclude(chr);
        if (Node_I != null) Node_I.exclude(chr);
        if (Node_J != null) Node_J.exclude(chr);
        if (Node_K != null) Node_K.exclude(chr);
        if (Node_L != null) Node_L.exclude(chr);
        if (Node_M != null) Node_M.exclude(chr);
        if (Node_N != null) Node_N.exclude(chr);
        if (Node_O != null) Node_O.exclude(chr);
        if (Node_P != null) Node_P.exclude(chr);
        if (Node_Q != null) Node_Q.exclude(chr);
        if (Node_R != null) Node_R.exclude(chr);
        if (Node_S != null) Node_S.exclude(chr);
        if (Node_T != null) Node_T.exclude(chr);
        if (Node_U != null) Node_U.exclude(chr);
        if (Node_V != null) Node_V.exclude(chr);
        if (Node_W != null) Node_W.exclude(chr);
        if (Node_X != null) Node_X.exclude(chr);
        if (Node_Y != null) Node_Y.exclude(chr);
        if (Node_Z != null) Node_Z.exclude(chr);
    }


    public void include(char chr, int layer)// for green
    {
        include(chr, layer, 0);
    }


    private void include(char chr, int layer, int currentlayer)// for green
    {
        if (currentlayer == layer){
            if (Node_A != null && chr != 'a') Node_A = null;
            if (Node_B != null && chr != 'b') Node_B = null;
            if (Node_C != null && chr != 'c') Node_C = null;
            if (Node_D != null && chr != 'd') Node_D = null;
            if (Node_E != null && chr != 'e') Node_E = null;
            if (Node_F != null && chr != 'f') Node_F = null;
            if (Node_G != null && chr != 'g') Node_G = null;
            if (Node_H != null && chr != 'h') Node_H = null;
            if (Node_I != null && chr != 'i') Node_I = null;
            if (Node_J != null && chr != 'j') Node_J = null;
            if (Node_K != null && chr != 'k') Node_K = null;
            if (Node_L != null && chr != 'l') Node_L = null;
            if (Node_M != null && chr != 'm') Node_M = null;
            if (Node_N != null && chr != 'n') Node_N = null;
            if (Node_O != null && chr != 'o') Node_O = null;
            if (Node_P != null && chr != 'p') Node_P = null;
            if (Node_Q != null && chr != 'q') Node_Q = null;
            if (Node_R != null && chr != 'r') Node_R = null;
            if (Node_S != null && chr != 's') Node_S = null;
            if (Node_T != null && chr != 't') Node_T = null;
            if (Node_U != null && chr != 'u') Node_U = null;
            if (Node_V != null && chr != 'v') Node_V = null;
            if (Node_W != null && chr != 'w') Node_W = null;
            if (Node_X != null && chr != 'x') Node_X = null;
            if (Node_Y != null && chr != 'y') Node_Y = null;
            if (Node_Z != null && chr != 'z') Node_Z = null;
        }

        else {
            if (Node_A != null) Node_A.include(chr, layer, currentlayer + 1);
            if (Node_B != null) Node_B.include(chr, layer, currentlayer + 1);
            if (Node_C != null) Node_C.include(chr, layer, currentlayer + 1);
            if (Node_D != null) Node_D.include(chr, layer, currentlayer + 1);
            if (Node_E != null) Node_E.include(chr, layer, currentlayer + 1);
            if (Node_F != null) Node_F.include(chr, layer, currentlayer + 1);
            if (Node_G != null) Node_G.include(chr, layer, currentlayer + 1);
            if (Node_H != null) Node_H.include(chr, layer, currentlayer + 1);
            if (Node_I != null) Node_I.include(chr, layer, currentlayer + 1);
            if (Node_J != null) Node_J.include(chr, layer, currentlayer + 1);
            if (Node_K != null) Node_K.include(chr, layer, currentlayer + 1);
            if (Node_L != null) Node_L.include(chr, layer, currentlayer + 1);
            if (Node_M != null) Node_M.include(chr, layer, currentlayer + 1);
            if (Node_N != null) Node_N.include(chr, layer, currentlayer + 1);
            if (Node_O != null) Node_O.include(chr, layer, currentlayer + 1);
            if (Node_P != null) Node_P.include(chr, layer, currentlayer + 1);
            if (Node_Q != null) Node_Q.include(chr, layer, currentlayer + 1);
            if (Node_R != null) Node_R.include(chr, layer, currentlayer + 1);
            if (Node_S != null) Node_S.include(chr, layer, currentlayer + 1);
            if (Node_T != null) Node_T.include(chr, layer, currentlayer + 1);
            if (Node_U != null) Node_U.include(chr, layer, currentlayer + 1);
            if (Node_V != null) Node_V.include(chr, layer, currentlayer + 1);
            if (Node_W != null) Node_W.include(chr, layer, currentlayer + 1);
            if (Node_X != null) Node_X.include(chr, layer, currentlayer + 1);
            if (Node_Y != null) Node_Y.include(chr, layer, currentlayer + 1);
            if (Node_Z != null) Node_Z.include(chr, layer, currentlayer + 1);
        }
    }


    private void exclude(char chr, int layer, int currentlayer)//for yellow   uhhhhhhh, i thought it will be easyer, aghhhhhh
    {
        if (currentlayer == layer){
            if (Node_A != null && chr == 'a') Node_A = null;
            else if (Node_B != null && chr == 'b') Node_B = null;
            else if (Node_C != null && chr == 'c') Node_C = null;
            else if (Node_D != null && chr == 'd') Node_D = null;
            else if (Node_E != null && chr == 'e') Node_E = null;
            else if (Node_F != null && chr == 'f') Node_F = null;
            else if (Node_G != null && chr == 'g') Node_G = null;
            else if (Node_H != null && chr == 'h') Node_H = null;
            else if (Node_I != null && chr == 'i') Node_I = null;
            else if (Node_J != null && chr == 'j') Node_J = null;
            else if (Node_K != null && chr == 'k') Node_K = null;
            else if (Node_L != null && chr == 'l') Node_L = null;
            else if (Node_M != null && chr == 'm') Node_M = null;
            else if (Node_N != null && chr == 'n') Node_N = null;
            else if (Node_O != null && chr == 'o') Node_O = null;
            else if (Node_P != null && chr == 'p') Node_P = null;
            else if (Node_Q != null && chr == 'q') Node_Q = null;
            else if (Node_R != null && chr == 'r') Node_R = null;
            else if (Node_S != null && chr == 's') Node_S = null;
            else if (Node_T != null && chr == 't') Node_T = null;
            else if (Node_U != null && chr == 'u') Node_U = null;
            else if (Node_V != null && chr == 'v') Node_V = null;
            else if (Node_W != null && chr == 'w') Node_W = null;
            else if (Node_X != null && chr == 'x') Node_X = null;
            else if (Node_Y != null && chr == 'y') Node_Y = null;
            else if (Node_Z != null && chr == 'z') Node_Z = null;
        }


        if (Node_A != null) Node_A.exclude(chr, layer, currentlayer + 1);
        if (Node_B != null) Node_B.exclude(chr, layer, currentlayer + 1);
        if (Node_C != null) Node_C.exclude(chr, layer, currentlayer + 1);
        if (Node_D != null) Node_D.exclude(chr, layer, currentlayer + 1);
        if (Node_E != null) Node_E.exclude(chr, layer, currentlayer + 1);
        if (Node_F != null) Node_F.exclude(chr, layer, currentlayer + 1);
        if (Node_G != null) Node_G.exclude(chr, layer, currentlayer + 1);
        if (Node_H != null) Node_H.exclude(chr, layer, currentlayer + 1);
        if (Node_I != null) Node_I.exclude(chr, layer, currentlayer + 1);
        if (Node_J != null) Node_J.exclude(chr, layer, currentlayer + 1);
        if (Node_K != null) Node_K.exclude(chr, layer, currentlayer + 1);
        if (Node_L != null) Node_L.exclude(chr, layer, currentlayer + 1);
        if (Node_M != null) Node_M.exclude(chr, layer, currentlayer + 1);
        if (Node_N != null) Node_N.exclude(chr, layer, currentlayer + 1);
        if (Node_O != null) Node_O.exclude(chr, layer, currentlayer + 1);
        if (Node_P != null) Node_P.exclude(chr, layer, currentlayer + 1);
        if (Node_Q != null) Node_Q.exclude(chr, layer, currentlayer + 1);
        if (Node_R != null) Node_R.exclude(chr, layer, currentlayer + 1);
        if (Node_S != null) Node_S.exclude(chr, layer, currentlayer + 1);
        if (Node_T != null) Node_T.exclude(chr, layer, currentlayer + 1);
        if (Node_U != null) Node_U.exclude(chr, layer, currentlayer + 1);
        if (Node_V != null) Node_V.exclude(chr, layer, currentlayer + 1);
        if (Node_W != null) Node_W.exclude(chr, layer, currentlayer + 1);
        if (Node_X != null) Node_X.exclude(chr, layer, currentlayer + 1);
        if (Node_Y != null) Node_Y.exclude(chr, layer, currentlayer + 1);
        if (Node_Z != null) Node_Z.exclude(chr, layer, currentlayer + 1);
    }




    public boolean CutBrokenBranches(int layer) //recursions again uuuughhh         we call this shit to chek is branch end or it is dead end. if dead end, me cut it of
    {
        //System.out.println(layer);
        if(layer==5){
            return false;
        }

        if (Node_A != null){
            if(Node_A.CutBrokenBranches(layer+1)){
                Node_A = null;
            }
        }
        if (Node_B != null) {
                if (Node_B.CutBrokenBranches(layer + 1)) {
                    Node_B = null;
                }
            }
        if (Node_C != null) {
                if (Node_C.CutBrokenBranches(layer + 1)) {
                    Node_C = null;
                }
            }
        if (Node_D != null) {
                if (Node_D.CutBrokenBranches(layer + 1)) {
                    Node_D = null;
                    
                }
            }
        if (Node_E != null) {
                if (Node_E.CutBrokenBranches(layer + 1)) {
                    Node_E = null;
                    
                }
            }
        if (Node_F != null) {
                if (Node_F.CutBrokenBranches(layer + 1)) {
                    Node_F = null;
                    
                }
            }
        if (Node_G != null) {
                if (Node_G.CutBrokenBranches(layer + 1)) {
                    Node_G = null;
                    
                }
            }
        if (Node_H != null) {
                if (Node_H.CutBrokenBranches(layer + 1)) {
                    Node_H = null;
                    
                }
            }
        if (Node_I != null) {
                if (Node_I.CutBrokenBranches(layer + 1)) {
                    Node_I = null;
                    
                }
            }
        if (Node_J != null) {
                if (Node_J.CutBrokenBranches(layer + 1)) {
                    Node_J = null;
                    
                }
            }
        if (Node_K != null) {
                if (Node_K.CutBrokenBranches(layer + 1)) {
                    Node_K = null;
                    
                }
            }
        if (Node_L != null) {
                if (Node_L.CutBrokenBranches(layer + 1)) {
                    Node_L = null;
                    
                }
            }
        if (Node_M != null) {
                if (Node_M.CutBrokenBranches(layer + 1)) {
                    Node_M = null;
                    
                }
            }
        if (Node_N != null) {
                if (Node_N.CutBrokenBranches(layer + 1)) {
                    Node_N = null;
                    
                }
            }
        if (Node_O != null) {
                if (Node_O.CutBrokenBranches(layer + 1)) {
                    Node_O = null;
                    
                }
            }
        if (Node_P != null) {
                if (Node_P.CutBrokenBranches(layer + 1)) {
                    Node_P = null;
                    
                }
            }
        if (Node_Q != null) {
                if (Node_Q.CutBrokenBranches(layer + 1)) {
                    Node_Q = null;
                    
                }
            }
        if (Node_R != null) {
                if (Node_R.CutBrokenBranches(layer + 1)) {
                    Node_R = null;
                    
                }
            }
        if (Node_S != null) {
                if (Node_S.CutBrokenBranches(layer + 1)) {
                    Node_S = null;
                    
                }
            }
        if (Node_T != null) {
                if (Node_T.CutBrokenBranches(layer + 1)) {
                    Node_T = null;
                    
                }
            }
        if (Node_U != null) {
                if (Node_U.CutBrokenBranches(layer + 1)) {
                    Node_U = null;
                    
                }
            }
        if (Node_V != null) {
                if (Node_V.CutBrokenBranches(layer + 1)) {
                    Node_V = null;
                    
                }
            }
        if (Node_W != null) {
                if (Node_W.CutBrokenBranches(layer + 1)) {
                    Node_W = null;
                    
                }
            }
        if (Node_X != null) {
                if (Node_X.CutBrokenBranches(layer + 1)) {
                    Node_X = null;
                    
                }
            }
        if (Node_Y != null) {
                if (Node_Y.CutBrokenBranches(layer + 1)) {
                    Node_Y = null;
                    
                }
            }
        if (Node_Z != null) {
                if (Node_Z.CutBrokenBranches(layer + 1)) {
                    Node_Z = null;
                    
                }
            }

        if(     Node_A == null && Node_B == null && Node_C == null && Node_D == null &&
                Node_E == null && Node_F == null && Node_G == null && Node_H == null &&
                Node_I == null && Node_J == null && Node_K == null && Node_L == null &&
                Node_M == null && Node_N == null && Node_O == null && Node_P == null &&
                Node_Q == null && Node_R == null && Node_S == null && Node_T == null &&
                Node_U == null && Node_V == null && Node_W == null && Node_X == null &&
                Node_Y == null && Node_Z == null)
        {
            return true;
        }
        return false;
    }


    public String get(){
        if (Node_A != null) return 'a' + Node_A.get();
        if (Node_B != null) return 'b' + Node_B.get();
        if (Node_C != null) return 'c' + Node_C.get();
        if (Node_D != null) return 'd' + Node_D.get();
        if (Node_E != null) return 'e' + Node_E.get();
        if (Node_F != null) return 'f' + Node_F.get();
        if (Node_G != null) return 'g' + Node_G.get();
        if (Node_H != null) return 'h' + Node_H.get();
        if (Node_I != null) return 'i' + Node_I.get();
        if (Node_J != null) return 'j' + Node_J.get();
        if (Node_K != null) return 'k' + Node_K.get();
        if (Node_L != null) return 'l' + Node_L.get();
        if (Node_M != null) return 'm' + Node_M.get();
        if (Node_N != null) return 'n' + Node_N.get();
        if (Node_O != null) return 'o' + Node_O.get();
        if (Node_P != null) return 'p' + Node_P.get();
        if (Node_Q != null) return 'q' + Node_Q.get();
        if (Node_R != null) return 'r' + Node_R.get();
        if (Node_S != null) return 's' + Node_S.get();
        if (Node_T != null) return 't' + Node_T.get();
        if (Node_U != null) return 'u' + Node_U.get();
        if (Node_V != null) return 'v' + Node_V.get();
        if (Node_W != null) return 'w' + Node_W.get();
        if (Node_X != null) return 'x' + Node_X.get();
        if (Node_Y != null) return 'y' + Node_Y.get();
        if (Node_Z != null) return 'z' + Node_Z.get();
        return "";
    }


    public Node copy(){
        Node newNode = new Node();

        if (Node_A != null) newNode.Node_A = Node_A.copy();
        if (Node_B != null) newNode.Node_B = Node_B.copy();
        if (Node_C != null) newNode.Node_C = Node_C.copy();
        if (Node_D != null) newNode.Node_D = Node_D.copy();
        if (Node_E != null) newNode.Node_E = Node_E.copy();
        if (Node_F != null) newNode.Node_F = Node_F.copy();
        if (Node_G != null) newNode.Node_G = Node_G.copy();
        if (Node_H != null) newNode.Node_H = Node_H.copy();
        if (Node_I != null) newNode.Node_I = Node_I.copy();
        if (Node_J != null) newNode.Node_J = Node_J.copy();
        if (Node_K != null) newNode.Node_K = Node_K.copy();
        if (Node_L != null) newNode.Node_L = Node_L.copy();
        if (Node_M != null) newNode.Node_M = Node_M.copy();
        if (Node_N != null) newNode.Node_N = Node_N.copy();
        if (Node_O != null) newNode.Node_O = Node_O.copy();
        if (Node_P != null) newNode.Node_P = Node_P.copy();
        if (Node_Q != null) newNode.Node_Q = Node_Q.copy();
        if (Node_R != null) newNode.Node_R = Node_R.copy();
        if (Node_S != null) newNode.Node_S = Node_S.copy();
        if (Node_T != null) newNode.Node_T = Node_T.copy();
        if (Node_U != null) newNode.Node_U = Node_U.copy();
        if (Node_V != null) newNode.Node_V = Node_V.copy();
        if (Node_W != null) newNode.Node_W = Node_W.copy();
        if (Node_X != null) newNode.Node_X = Node_X.copy();
        if (Node_Y != null) newNode.Node_Y = Node_Y.copy();
        if (Node_Z != null) newNode.Node_Z = Node_Z.copy();

        return newNode;
    }
}
