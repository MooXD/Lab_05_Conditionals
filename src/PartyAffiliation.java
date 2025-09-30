import java.util.Scanner;

public class PartyAffiliation {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String user = "";
        System.out.println("Enter a capital letter for your political party affiliation [D R I O]:");
        user = in.nextLine();

        if (user.equals("D")) {
            System.out.println("Your logo is Elephant");
        }
        if (user.equals("R")) {
            System.out.println("Your logo is Donkey");
        }
        if (user.equals("I")) {
            System.out.println("Your logo is Person");
        }
        if (user.equals("O")) {
            System.out.println("Your logo is Other");
        }
    }
}