import java.util.Scanner;

public class TaskTwo {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        double sum = 0;
        int count = 0;

        while(count<10){
        System.out.println("ENTER SCORES TO CALCULATE AVERAGE: ");
        double input = scanner.nextInt();
        sum = sum +input;
        count++;
        }
        System.out.println("Average of ten numbers: "+sum/10);
    }
}
