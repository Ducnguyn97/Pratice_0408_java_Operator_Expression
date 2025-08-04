import java.util.Scanner;

public class Rectangle {
    public static void main(String[] args) {
        float width;
        float height;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter width");
        width = scanner.nextFloat();
        System.out.println("Enter height");
        height = scanner.nextFloat();
        float area = width * height;
        float perimeter = 2*(width + height);
        System.out.println("Area of rectangle is: " + area);
        System.out.println("Perimeter of rectangle is: "+ perimeter);

    }
}
