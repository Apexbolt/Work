import java.util.InputMismatchException;
import java.util.Scanner;

public class TaskTen {
 public static void main(String[] args){
         Scanner scanner = new Scanner(System.in);
         double sum = 0;
         int count = 1;
         boolean tenValid = false;

         while (!tenValid) {
             System.out.println("ENTER SCORES TO PROCESS: ");
             try{
             int input = scanner.nextInt();
              sum = sum + input;
              count++;
              if(count == 11) {
                 tenValid = true;
                  System.out.println("Sum of numbers = "+sum);
                  System.out.println("Average of numbers = "+ sum/10);
              }
             }
             catch (InputMismatchException e) {
                 System.out.println("Enter valid number between 0 and 100");
                 scanner.nextLine();
                 continue;
              }
             }
      }
}
