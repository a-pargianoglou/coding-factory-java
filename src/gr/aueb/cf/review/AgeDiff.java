package gr.aueb.cf.review;

/**
 * Έστω ένας πίνακας ακεραίων που περιέχει ηλικίες ατόμων σε έτη.
 * και έστω age είναι η ηλικία ενός ατόμου.
 *
 * Γράψτε μια μέθοδο που να επιστρέφει την ηλικιακή διαφορά του ατόμου αυτού από τη μέγιστη ηλικία του πίνακα
 */
public class AgeDiff {

    public static void main(String[] args) {


    }

    /**
     * Υπολογίζει την ηλικιακή διαφορά ενός ατόμου από τη μέγιστη ηλικία του πίνακα
     * @param ages Ο πίνακας με τις ηλικίες.
     * @param age Η ηλικία του ατόμου
     * @return Η γλικιακή διαφορά του ατόμου απο τη μέγιστη ηλικία του πίνακα
     */
    public static int getAgeDiff(int[] ages, int age) {
        if (ages == null || ages.length == 0) return 0;

        int maxAge = ages[0];

        for (int a : ages) {
            if (a > maxAge) {
                maxAge = a;
            }
        }

        return maxAge - age;

    }


}
