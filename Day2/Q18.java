import java.util.Scanner;
public class Q18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num1 = sc.nextInt();
        System.out.println(num1>0 ? "The number is positive" : "The number is negative");
        sc.close();
    }
}