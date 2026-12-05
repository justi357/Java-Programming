package Day3;
import java.util.Scanner;
public class lastdigitsame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter the second number: ");
        int num2 = sc.nextInt();
        int num1last=num1%10;
        int num2last=num2%10;
        if(num1last == num2last){
            System.out.println("same");
        }
        else{
            System.out.println("different");
        }
        sc.close();
    }
}
