package Day3;
import java.util.Scanner;
public class divisibleby3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int last=num%10;
        if(last%3==0){
            System.out.println("Divisible");
        }
        else{
            System.out.println("Not divisible");
        }
        sc.close();
    }
}
