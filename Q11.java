import java.util.Scanner;
public class Q11{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the character:");
        char character=sc.next().charAt(0);
        System.out.println((int)character);
        sc.close();
    }
}