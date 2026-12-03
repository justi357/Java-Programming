import java.util.Scanner;
public class Q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the octal number: ");
        String oct= sc.next();
        System.out.println(Integer.parseInt(oct, 8));
        sc.close();
    }
}