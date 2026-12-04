import java.util.Scanner;
public class Q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num1 = sc.nextInt();
        int digit = num1 / 10;
        System.out.println("The number without the last digit is " + digit);
        sc.close();
    }
}