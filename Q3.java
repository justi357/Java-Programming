import java.util.Scanner;
public class Q3{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the message:");
        String word=sc.nextLine();
        System.out.print("The message is:"+word);
        sc.close();
    }
}