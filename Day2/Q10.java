import java.util.Scanner;
public class Q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num1 = sc.nextInt();
        int fdigit = num1 / 100;
        int ldigit=num1 % 10;
        int sum = fdigit + ldigit;
        System.out.println("The sum of first and last digits is " + sum);
        sc.close();
    }
}