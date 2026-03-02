 /**
 * OOPSBannerApp
 *
 * UC3 - Render OOPS as Banner using String.join()
 *
 * This version refactors UC2 by replacing string concatenation (+)
 * with String.join() for better readability and memory efficiency.
 *
 * @author Zaid
 * @version 3.0
 */
public class OOPSBannerApp {

    /**
     * Main method - Entry point of the application
     * @param args Command-line arguments
     */
    public static void main(String[] args) {

        // Line 1
        System.out.println(String.join("",
                "  *****  ",
                "  *****  ",
                "  ****** ",
                "  *****  "));

        // Line 2
        System.out.println(String.join("",
                " *     * ",
                " *     * ",
                " *     * ",
                " *     * "));

        // Line 3
        System.out.println(String.join("",
                "*       *",
                "*       *",
                "*       *",
                "*       *"));

        // Line 4
        System.out.println(String.join("",
                "*       *",
                "*       *",
                " ******  ",
                "  *****  "));

        // Line 5
        System.out.println(String.join("",
                "*       *",
                "*       *",
                "*        ",
                "       * "));

        // Line 6
        System.out.println(String.join("",
                " *     * ",
                " *     * ",
                "*        ",
                " *     * "));

        // Line 7
        System.out.println(String.join("",
                "  *****  ",
                "  *****  ",
                "*        ",
                "  *****  "));
    }
}
