import java.util.Scanner;
public class Q20{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter an integer:");
        int num=sc.nextInt();
        System.out.print("Enter a character:");
        char ch=sc.next().charAt(0);
        System.out.print("Enter a float:");
        float f=sc.nextFloat();
        System.out.print("Enter a double:");
        double d=sc.nextDouble();
        System.out.println(Integer.SIZE);
        System.out.println(Character.SIZE);
        System.out.println(Float.SIZE);
        System.out.println(Double.SIZE);
        sc.close();
    }
}