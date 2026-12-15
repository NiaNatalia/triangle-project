public class Triangle {

    // Calculate triangle area
    public static double calculateArea(double base, double height) {
        return 0.5 * base * height;
    }

    // Calculate triangle perimeter
    public static double calculatePerimeter(double a, double b, double c) {
        return a + b + c;
    }

    public static void main(String[] args) {

        double base = 10;
        double height = 6;

        double sideA = 10;
        double sideB = 8;
        double sideC = 6;

        System.out.println("Triangle Area: " + calculateArea(base, height));
        System.out.println("Triangle Perimeter: " +
                calculatePerimeter(sideA, sideB, sideC));
    }
}