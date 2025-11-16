import java.util.Scanner;

public class PrintDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int n = 0;
        int temp = num;
        while (temp > 0) {
            int digit = temp % 10;
            n = n * 10 + digit;
            temp = temp / 10;
        }
        System.out.println("Digits of the number are:");
        while (n > 0) {
            int digit = n % 10;
            System.out.println(digit);
            n= n/ 10;
        }

        sc.close();
    }
}
