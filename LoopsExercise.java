import java.util.Scanner;

public class LoopsExercise {
    public static void loopsExercise() {
        Scanner sc = new Scanner(System.in);

        char choice;

        do { 
            System.out.print("Eneter first integer: ");
            int num1 = sc.nextInt();

            System.out.print("Enter second integer: ");
            int num2 = sc.nextInt();

            int result = num1 * num2;
            System.out.println("Result: " + result);

            sc.nextLine(); // clear buffer

            System.out.print("Do you want to continue? (Yes/No): ");
            String input = sc.nextLine();

            choice = input.charAt(0); //extracts first character

        } while (choice == 'y' || choice == 'Y');
        sc.close();
    }

    public static void main(String[] args) {
        loopsExercise();
    }
}
