import java.util.Scanner;
public class TrianglePerimeter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the first side of the triangle: ");
        double side1 = sc.nextDouble();
        System.out.print("Enter the length of the second side of the triangle: ");
        double side2 = sc.nextDouble();
        System.out.print("Enter the length of the third side of the triangle: ");
        double side3 = sc.nextDouble();
        double perimeter = side1 + side2 + side3;
        System.out.println("The perimeter of the triangle is: " + perimeter);
        sc.close();
    }
}