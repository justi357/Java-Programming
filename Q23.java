import java.util.Scanner;
public class Q23{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your blood group:");
        String bloodGroup=sc.next();
        System.out.println("Blood Group: " + bloodGroup);
        sc.close();
    }
}