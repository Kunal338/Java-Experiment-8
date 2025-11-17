import java.util.Scanner;

class CheckArgumentException extends Exception {
    CheckArgumentException(String s) {
        super(s);
    }
}

public class CheckArguments {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("KUNAL 24csu338");

        try {
            System.out.print("Enter number of arguments: ");
            int n = sc.nextInt();

            if (n < 5) {
                throw new CheckArgumentException("At least 5 arguments required!");
            }

            int sum = 0;
            System.out.println("Enter the values:");

            for (int i = 0; i < n; i++) {
                sum += sc.nextInt();
            }

            System.out.println("Sum of arguments = " + sum);

        } catch (CheckArgumentException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Invalid input!");
        }
    }
}
