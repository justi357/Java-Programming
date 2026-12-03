import java.util.Scanner;
public class Q6{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number:");
        double num=sc.nextDouble();
        System.out.printf("The number is:%.2f", num);
        sc.close();
    }
}