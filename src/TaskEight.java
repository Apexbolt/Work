import java.util.Scanner;

public class TaskEight {
    public static void main(String[] args){
     Scanner scanner = new Scanner(System.in);
         double sum = 0;
         int count = 1;
         boolean tenValid = false;

         while (!tenValid) {
             System.out.println("ENTER SCORES BETWEEN 0-100 TO PROCESS: ");
             int input = scanner.nextInt();
             if(input < 0 || input >100){
                 System.out.println("Enter valid number between 0 and 100");
                 continue;
             }
             else{
             sum = sum + input;
             count++;
             if(count == 11) {
                 tenValid = true;
                  System.out.println("Sum of numbers = "+sum);
             }
             }
         }
     }
}
