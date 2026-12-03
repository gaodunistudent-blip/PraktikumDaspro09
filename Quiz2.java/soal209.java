import java.util.Scanner;

public class soal209 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number of canteens : ");
        int n = sc.nextInt();
        System.out.print("Number of days : ");
        int d = sc.nextInt();

        if (n <= 0 || d <= 0) {
            System.out.println("Number of canteens and days must be > 0.");
        } else {
            int i = 1;
            int totalAll = 0;
            int best = 1;
            int max = 0;
            int quiet = 0;

            while (i <= n) {
                System.out.println("Canteen " + i);
                int total = 0;

                for (int j = 1; j <= d; j++) {
                    int rev;
                    do {
                        System.out.print("Revenue on day " + j + ": ");
                        rev = sc.nextInt();
                        if (rev < 0) {
                            System.out.println("Must not be negative. Please re-enter!");
                        }
                    } while (rev < 0);

                    total = total + rev;
                    if (rev < 100) {
                        quiet = quiet + 1;
                    }
                }

                double avg = (double) total / d;
                System.out.println("Canteen " + i + " - total: " + total + ", average per day: " + avg);

                totalAll = totalAll + total;

                if (total > max) {
                    max = total;
                    best = i;
                }

                i = i + 1;
            }

            System.out.println("Total of all canteens: " + totalAll);
            System.out.println("Best canteen: " + best);
            System.out.println("Quiet days (< 100): " + quiet);
        }

        sc.close();
    }
}
