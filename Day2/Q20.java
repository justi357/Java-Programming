import java.util.Scanner;
public class Q20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the marks: ");
        int mark = sc.nextInt();
        System.out.println(mark>35 ? "Passed" : "Failed");
        sc.close();
    }
}