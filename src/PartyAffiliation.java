import java.util.Scanner;
public class PartyAffiliation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your party affiliation:");
        System.out.println("D for Democrat");
        System.out.println("R for Republican");
        System.out.println("I for Independent");
        System.out.print("Your choice: ");
        String input = scanner.nextLine().toUpperCase();

        if (input.equals("D")) {
            System.out.println("You get a Democratic Donkey.");
        } else if (input.equals("R")) {
            System.out.println("You get an Electoral Elephant.");
        } else if (input.equals("I")) {
            System.out.println("You get an Independent Person.");
        } else {
            System.out.println("Other");
        }
    }
}