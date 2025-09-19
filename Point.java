import java.util.Scanner;

public class PointDistanceApp {
    public static void main(String[] args) {
     System.out.println("Upasna 24csu225");
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter x1: ");
        float x1 = scanner.nextFloat();
        System.out.print("Enter y1: ");
        float y1 = scanner.nextFloat();

        System.out.print("Enter x2: ");
        float x2 = scanner.nextFloat();
        System.out.print("Enter y2: ");
        float y2 = scanner.nextFloat();

        Point p1 = new Point(x1, y1);
        Point p2 = new Point(x2, y2);

        System.out.printf("Point 1 is ( %.2f, %.2f )%n", p1.getX(), p1.getY());
        System.out.printf("Point 2 is ( %.2f, %.2f )%n", p2.getX(), p2.getY());

        double dist = Point.distance(p1, p2);
        System.out.printf("Distance = %.4f%n", dist);

        scanner.close();
    }
}

class Point {
    private float x;
    private float y;

    public Point() {
        this.x = 0f;
        this.y = 0f;
    }

    public Point(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public float getX() { return x; }
    public void setX(float x) { this.x = x; }

    public float getY() { return y; }
    public void setY(float y) { this.y = y; }

    public static double distance(Point p1, Point p2) {
        double dx = p1.x - p2.x;
        double dy = p1.y - p2.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
