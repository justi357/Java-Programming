import java.util.Scanner;
public class Q21{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your roll no:");
        int rollno=sc.nextInt();
        System.out.print("Enter your name:");
        String name=sc.next();
        System.out.println("Roll No: " + rollno);
        System.out.println("Name: " + name);
        sc.close();
    }
}