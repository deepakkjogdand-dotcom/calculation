import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculation sd = new Calculation();

        System.out.println("Enter first no :");
        int n1 = sc.nextInt();

        System.out.println("Enter second no :");
        int n2 = sc.nextInt();

        System.out.println("Select your choice :");
        int choice = sc.nextInt();

        if (choice == 1) {
            int r1 = sd.add(n1, n2);
            System.out.println("Sum is : " + r1);
        }
        else if (choice == 2) {
            int r2 = sd.sub(n1, n2);
            System.out.println("Addition is : " + r2);
        }
        else {
            System.out.println("चुकीचा पर्याय निवडला आहे!");
        }

        sc.close();
    }
}