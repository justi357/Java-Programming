import java.util.Scanner;
public class Q25{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your address:");
        String address=sc.nextLine();
        System.out.println(address.split(",")[0] + "\n" + address.split(",")[1] + "\n" + address.split(",")[2]);
        sc.close();
    }
}