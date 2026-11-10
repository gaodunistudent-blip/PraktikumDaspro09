package exp1;

import java.util.Scanner;

public class GroupScoreAttendanceNo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int i = 1, j, score;
        float totalScore, avgScore;

        while (i <= 6) {
            System.out.println("Group " + i);
            totalScore = 0;
            
            for (j = 1; j <= 5; j++) {
                System.out.print(" Score from Rater Group " + j + ": ");
                score = sc.nextInt();
                totalScore += score;
            }
            
            avgScore = totalScore / 5;
            System.out.println("Group " + i + ": average score = " + avgScore);
            i++;
        }
        sc.close();
    }
}
