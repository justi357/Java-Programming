import java.util.Scanner;
public class Q11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num1 = sc.nextInt();
        int digits = (num1 / 10) % 10;
        System.out.println("The number without the last and first digit is " + digits);
        sc.close();
    }
}