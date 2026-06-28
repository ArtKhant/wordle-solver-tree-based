public class FeedBack {
    private static final int BLACK = -1;
    private static final int YELLOW = 0;
    private static final int GREEN = 1;

    private int[] feedback;

    public int[] getFeedback(String input){
        this.feedback = new int[5];

        for(int i = 0; i<5; i++){
            char c = input.charAt(i);
            switch (c){
                case 'b', 'B': this.feedback[i] = BLACK; break;
                case 'y', 'Y': this.feedback[i] = YELLOW; break;
                case 'g', 'G': this.feedback[i] = GREEN; break;
                default: System.out.println("wrong letter: " + c); break;

            }
        }
        return this.feedback;
    }

}
