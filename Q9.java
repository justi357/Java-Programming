import java.util.Scanner;
public class Q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the hexadecimal number: ");
        String hex= sc.next();
        System.out.println(Integer.parseInt(hex, 16));
        sc.close();
    }
}