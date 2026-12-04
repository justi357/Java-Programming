import java.util.Scanner;
public class Q13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num1 = sc.nextInt();
        int square = num1 * num1;
        System.out.println("The square of the number is " + square);
        sc.close();
    }
}