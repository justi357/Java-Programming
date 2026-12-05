package Day3;
import java.util.Scanner;
public class last3digitOddEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        int last = num % 10;
        if (last % 2 == 0) {
            System.out.println(" Even");
        } else {
            System.out.println("Odd");
        }
        sc.close();
    }
}
