import java.util.Scanner;
public class cylinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the radius of the cylinder: ");
        double radius = sc.nextDouble();
        System.out.print("Enter the height of the cylinder: ");
        double height = sc.nextDouble();
        double surfaceArea = 2 * 3.14 * radius * (radius + height);
        double volume = 3.14 * radius * radius * height;
        System.out.println("The surface area of the cylinder is: " + surfaceArea);
        System.out.println("The volume of the cylinder is: " + volume);
        sc.close();
    }
}