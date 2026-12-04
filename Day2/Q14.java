import java.util.Scanner;
public class Q14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num1 = sc.nextInt();
        int cube = num1 * num1 * num1;
        System.out.println("The cube of the number is " + cube);
        sc.close();
    }
}