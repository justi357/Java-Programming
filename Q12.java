import java.util.Scanner;
public class Q12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the ASCII value: ");
        int asciiValue = sc.nextInt();
        char character = (char) asciiValue;
        System.out.println("The character is: " + character);
        sc.close();
    }
}