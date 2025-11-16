
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(".enter the first number");
        int num1=scanner.nextInt();
        System.out.println("enter the second number");
        int num2=scanner.nextInt();
        System.out.println(".enter the third number");
        int num3=scanner.nextInt();
        if(num1>=num2){
            if(num1>=num3){
                System.out.println(".the largest number is: " + num1);
            } else {
                System.out.println(".the largest number is: " + num3);
            }
        } else {
            if(num2>=num3){
                System.out.println(".the largest number is: " + num2);
            } else {
                System.out.println(".the largest number is: " + num3);
            }
            
        }
    }
}
