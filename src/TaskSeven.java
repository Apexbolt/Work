import java.util.Scanner;

public class TaskSeven {
    public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);
         double sum = 0;
         int count = 1;
         int evenCount = 0;

         while (count < 11) {
             System.out.println("ENTER SCORES TO PROCESS: ");
             double input = scanner.nextInt();
             if(input % 2 == 0){
                 sum = sum + input;
                 evenCount++;
             }
             count++;
         }
        System.out.println("Sum of even numbers in collection = "+sum);
         System.out.println("Average of even numbers in collection = "+sum/evenCount);
     }
}
