
import java.util.Scanner;

class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
}

public class MethodOverloading {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Calculator c = new Calculator();

        System.out.println("1. Add two integers");
        System.out.println("2. Add three integers");
        System.out.println("3. Add two decimal numbers");

        System.out.print("Choose option: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.print("Enter two numbers: ");
                int a = sc.nextInt();
                int b = sc.nextInt();

                System.out.println("Result: " + c.add(a, b));
                break;

            case 2:
                System.out.print("Enter three numbers: ");
                int x = sc.nextInt();
                int y = sc.nextInt();
                int z = sc.nextInt();

                System.out.println("Result: " + c.add(x, y, z));
                break;

            case 3:
                System.out.print("Enter two decimal numbers: ");
                double p = sc.nextDouble();
                double q = sc.nextDouble();

                System.out.println("Result: " + c.add(p, q));
                break;

            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }
}
