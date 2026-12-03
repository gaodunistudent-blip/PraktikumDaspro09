import java.util.Scanner;

public class soal109 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ask number of students
        System.out.print("Number of students : ");
        int n = sc.nextInt();

        double total = 0;
        int highest = 0;
        int lowest = 100;
        int pass = 0;
        int fail = 0;

        // loop for each student
        for (int i = 1; i <= n; i++) {
            int score;
            // keep asking until score is valid
            do {
                System.out.print("Score of student " + i + " : ");
                score = sc.nextInt();
                if (score < 0 || score > 100) {
                    System.out.println("Score must be 0-100. Please re-enter!");
                }
            } while (score < 0 || score > 100);

            total = total + score;

            // check highest
            if (score > highest) {
                highest = score;
            }
            // check lowest
            if (score < lowest) {
                lowest = score;
            }

            // count pass and fail
            if (score >= 60) {
                pass++;
            } else {
                fail++;
            }
        }

        double average = total / n;

        System.out.println("Average : " + average);
        System.out.println("Highest score : " + highest);
        System.out.println("Lowest score : " + lowest);
        System.out.println("Pass (>= 60) : " + pass);
        System.out.println("Fail : " + fail);

        sc.close();
    }
}