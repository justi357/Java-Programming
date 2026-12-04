import java.util.Scanner;
public class Q12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num1 = sc.nextInt();
        int absNum = Math.abs(num1);
        System.out.println("The absolute number is " + absNum);
        sc.close();
    }
}