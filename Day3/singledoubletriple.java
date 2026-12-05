package Day3;
import java.util.Scanner;
public class singledoubletriple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        if(num>=0 && num<=9){
            System.out.println("single");
        }
        else if(num>=10 && num<=99){
            System.out.println("double");
        }
        else if(num>=100 && num<=999){
            System.out.println("triple");   
        }
        sc.close();
    }
}
