import java.util.Scanner;

public class TaskFive {
        public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);
         double sum = 0;
         int count = 1;

         while (count < 11) {
             System.out.println("ENTER SCORES TO PROCESS: ");
             double input = scanner.nextInt();
             if(input % 2 == 0) sum = sum + input;
             count++;
         }
         System.out.println("Sum of even numbers in collection = "+sum);
     }
}
