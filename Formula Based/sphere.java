import java.util.Scanner;
public class sphere {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the radius of the sphere: ");
        double radius = sc.nextDouble();
        double surfaceArea = 4 * 3.14 * radius * radius;
        double volume = (4.0 / 3.0) * 3.14 * radius * radius * radius;
        System.out.println("The surface area of the sphere is: " + surfaceArea);
        System.out.println("The volume of the sphere is: " + volume);
        sc.close();
    }
}