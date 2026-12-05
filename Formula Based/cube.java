import java.util.Scanner;
public class cube {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the side length of the cube: ");
        double side = sc.nextDouble();
        double surfaceArea = 6 * side * side;
        double volume = side * side * side;
        double perimeter = 12 * side;
        System.out.println("Surface Area: " + surfaceArea);
        System.out.println("Volume: " + volume);
        System.out.println("Perimeter: " + perimeter);
        sc.close();
    }
}