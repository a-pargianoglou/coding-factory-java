package gr.aueb.cf.review;

/**
 * Ο frog ξεκινάει από ένα σημείο x και θέλει να φτάσει σε ένα σημείο y.
 * Ο frog μπορεί να πηδήξει jump μήκος jmp.
 */
public class FrogJumps {

    public static void main(String[] args) {



    }

    public static int getFrogJumps(int start, int end, int jump) {
        return (int) Math.ceil((double) (end - start) / jump);
    }



    public static int getFrogJumpsLinear(int start, int end, int jump) {
        int jumps = 0;
        while (start < end) {
            start += jump;
            jumps++;
        }
        return jumps;
    }

}
