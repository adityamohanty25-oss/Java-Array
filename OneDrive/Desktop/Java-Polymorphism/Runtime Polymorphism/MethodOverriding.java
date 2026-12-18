
import java.util.Scanner;

class Payment {

    void pay() {
        System.out.println("Processing payment...");
    }
}

class UPI extends Payment {

    @Override
    void pay() {
        System.out.println("Payment done using UPI");
    }
}

class CreditCard extends Payment {

    @Override
    void pay() {
        System.out.println("Payment done using Credit Card");
    }
}

class Cash extends Payment {

    @Override
    void pay() {
        System.out.println("Payment done using Cash");
    }
}


public class MethodOverriding {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Payment p;

        System.out.println("===== PAYMENT SYSTEM =====");
        System.out.println("1. UPI");
        System.out.println("2. Credit Card");
        System.out.println("3. Cash");

        System.out.print("Choose payment method: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                p = new UPI();
                p.pay();
                break;

            case 2:
                p = new CreditCard();
                p.pay();
                break;

            case 3:
                p = new Cash();
                p.pay();
                break;

            default:
                System.out.println("Invalid payment method!");
        }

        sc.close();
    }
}
