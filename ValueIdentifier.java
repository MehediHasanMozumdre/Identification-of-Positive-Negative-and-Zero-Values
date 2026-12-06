import java.util.Scanner;

public class ValueIdentifier {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int value;

        System.out.print("Input a number: ");
        value = input.nextInt();

        if (value > 0) {
            System.out.println("The value is Positive");
        }
        else if (value < 0) {
            System.out.println("The value is Negative");
        }
        else {
            System.out.println("The value is Zero");
        }

        input.close();
    }
}

