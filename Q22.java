import java.util.Scanner;
public class Q22{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your marks for maths:");
        int maths=sc.nextInt();
        System.out.print("Enter your marks for science:");
        int science=sc.nextInt();
        System.out.print("Enter your marks for english:");
        int english=sc.nextInt();
        System.out.print("Enter your marks for python:");
        int python=sc.nextInt();
        System.out.print("Enter your marks for GK:");
        int gk=sc.nextInt();
        System.out.println("Maths Marks: " + maths);
        System.out.println("Science Marks: " + science);
        System.out.println("English Marks: " + english);
        System.out.println("Python Marks: " + python);
        System.out.println("GK Marks: " + gk);
        sc.close();
    }
}