import java.util.Scanner;

public class BaseEx3Loop {

	// Print result for one integer
    private static void printResult(int number) {
        String oddOrEven = (number % 2 == 0) ? "pair" : "impair"; // find parity
        if (number > 0) {
            System.out.println("valeur positive et " + oddOrEven); // case > 0
        } else if (number == 0) {
            System.out.println("valeur égale à zéro.");             // case == 0 
        } else {
            System.out.println("valeur négative et " + oddOrEven);  // case < 0
        }
    }

    public static void main(String[] args) {
        System.out.println("Bonjour & bienvenue dans mon programme Java"); 
        if (args.length > 0) {
        		// -------------- CLI mode: process all arguments (3.3) ----------------------------
            for (String arg : args) {
                Scanner argScanner = new Scanner(arg); // single-arg scanner

                if (argScanner.hasNextInt()) {         // check if first token is an integer
                    int n = argScanner.nextInt();      //  consume integer token
                    if (!argScanner.hasNext()) {       //  ensure there's nothing else
                        printResult(n);                 // print result
                    } else {
                        System.out.println("Argument invalide: " + arg); // extra junk after the integer
                    }
                } else {
                    System.out.println("Argument invalide: " + arg);      // not an integer at all
                }

                argScanner.close(); // free scanner
            }
        } else {
        		// ------------- Interactive mode : 3.1 / 3.2 ------------------------------------
            Scanner cliScanner = new Scanner(System.in);
            while (true) {
                System.out.print("Entrez un nombre entier (ou 'q' pour quitter) : "); 

                if (cliScanner.hasNextInt()) {  // if next token is an integer
                    int n = cliScanner.nextInt(); // read it
                    printResult(n);               // print result
                } else {
                    String token = cliScanner.next(); // consume invalid token
                    if (token.equalsIgnoreCase("q")) { // user wants to quit
                        System.out.println("Au revoir...!"); // Bye
                        break;                               
                    }
                    System.out.println("Entrée invalide: " + token); // invalid token
                }
            }
            cliScanner.close(); // free scan
        }
    }
}
