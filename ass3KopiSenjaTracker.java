package exp1;
import java.util.Scanner;

public class ass3KopiSenjaTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number of cafe branches: ");
        int numBranches = sc.nextInt();

        int totalCustomers = 0;
        int totalItems = 0;

        for (int i = 1; i <= numBranches; i++) {
            System.out.print("Branch " + i + " customers: ");
            int customers = sc.nextInt();

            int branchItems = 0;

            for (int j = 1; j <= customers; j++) {
                System.out.print("Customer " + j + " items: ");
                int items = sc.nextInt();
                branchItems += items;
            }

            System.out.println("Branch " + i + " items: " + branchItems);

            totalCustomers += customers;
            totalItems += branchItems;
        }

        System.out.println("Total customers: " + totalCustomers);
        System.out.println("Total items: " + totalItems);

        sc.close();
    }
}
