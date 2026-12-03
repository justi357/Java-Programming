import java.util.Scanner;
public class Q18{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the day:");
        int d=sc.nextInt();
        System.out.print("Enter the month:");
        int m=sc.nextInt();
        System.out.print("Enter the year:");
        int y=sc.nextInt();
        System.out.printf("%02d/%02d/%04d", d, m, y);
        sc.close();
    }
}
