import java.util.Scanner;

public class BaseEx3Loop {

    // Print result for one integer (sign + parity)
    private static void printResult(int number) {
        String oddOrEven = (number % 2 == 0) ? "pair" : "impair";
        if (number > 0) {
            System.out.println("valeur positive et " + oddOrEven);
        } else if (number == 0) {
            System.out.println("valeur égale à zéro.");
        } else {
            System.out.println("valeur négative et " + oddOrEven);
        }
    }

    public static void main(String[] args) {
        System.out.println("Bonjour & bienvenue dans mon programme Java");

        if (args.length > 0) {
            // -------------- CLI mode: process all arguments (3.3) ----------------------------
            for (String arg : args) {
                Scanner ts = new Scanner(arg);          // single arg
                if (ts.hasNextInt() && !ts.hasNext()) { // ensure it's one int
                    int n = ts.nextInt();
                    printResult(n);
                } else {
                    System.out.println("Argument invalide: " + arg);
                }
                ts.close();
            }
        } else {
            // ------------- Interactive mode : 3.1 / 3.2 ------------------------------------
            Scanner sc = new Scanner(System.in);
            while (true) {
                System.out.print("Entrez un nombre entier (ou 'q' pour quitter) : ");

                if (sc.hasNextInt()) {
                    int n = sc.nextInt();    // read a valid int
                    printResult(n);
                } else {
                    String token = sc.next(); // consume invalid token
                    if (token.equalsIgnoreCase("q")) {
                        System.out.println("Au revoir...!");
                        break;                
                    }
                    System.out.println("Entrée invalide: " + token);
                }
            }
            sc.close();
        }
    }
}
