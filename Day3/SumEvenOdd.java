package Day3;
import java.util.Scanner;
public class SumEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter the 2nd number ");
        int num2 = sc.nextInt();
        int sum = num1 + num2;
        if (sum%2 == 0) {
            System.out.println("The sum is even: ");
        } else {
            System.out.println("The sum is odd: ");
        }
        sc.close();
    }
}