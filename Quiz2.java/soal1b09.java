import java.util.Scanner;

public class soal1b09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number of students : ");
        int n = sc.nextInt();

        int total = 0;
        int high = 0;
        int low = 100;
        int pass = 0;
        int rem = 0;

        for (int i = 1; i <= n; i++)
        {
            int score;
            do
            {
                System.out.print("Project score " + i + " : ");
                score = sc.nextInt();
                if (score < 0 || score > 100)
                {
                    System.out.println("Score must be 0-100. Please re-enter!");
                }
            } while (score < 0 || score > 100);

            total = total + score;

            if (score > high)
            {
                high = score;
            }

            if (score < low)
            {
                low = score;
            }

            if (score >= 70)
            {
                pass = pass + 1;
            }
            else
            {
                rem = rem + 1;
            }
        }

        double avg = (double) total / n;

        System.out.println("Average : " + avg);
        System.out.println("Highest score : " + high);
        System.out.println("Lowest score : " + low);
        System.out.println("Passed (>= 70) : " + pass);
        System.out.println("Remedial : " + rem);

        sc.close();
    }
}