package Day3;
import java.util.Scanner;
public class divisibleby2and5not8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        if(num%2==0 && num%5==0 && num%8!=0){
            System.out.println("divisible by 2 and 5 but not by 8");
        }
        else{
            System.out.println("not divisible by 2 and 5 or it is divisible by 8");
        }
        sc.close();
    }
}
