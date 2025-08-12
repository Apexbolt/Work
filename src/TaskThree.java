import java.util.Scanner;

public class TaskThree {
     public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);
         double sum = 0;
         int count = 0;

         while (count < 10) {
             System.out.println("ENTER SCORES TO PROCESS: ");
             double input = scanner.nextInt();
             sum = sum + input;
             count++;
         }
         System.out.println("Sum of ten numbers: "+sum);
         System.out.println("Average of ten numbers: " + sum / 10);
     }
}
