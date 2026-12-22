import java.util.Scanner;

class Point {
    double x;
    double y;

    Point(double x, double y) {
        this.x = x;
        this.y = y;
    }
}

class Line {
    Point p1;
    Point p2;

    Line(Point p1, Point p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    Double getLength() {
        return Math.sqrt(Math.pow(p2.x - p1.x, 2) + Math.pow(p2.y - p1.y, 2));
    }

    boolean isEqual(Line other) {
        return this.getLength().equals(other.getLength());
    }

    int compareTo(Line other) {
        return this.getLength().compareTo(other.getLength());
    }
}

public class LineComparison {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Line Comparison Computation Program");

        System.out.println("\nEnter coordinates for Line 1 (x1 y1 x2 y2):");
        Point p1 = new Point(sc.nextDouble(), sc.nextDouble());
        Point p2 = new Point(sc.nextDouble(), sc.nextDouble());
        Line line1 = new Line(p1, p2);

        System.out.println("Enter coordinates for Line 2 (x3 y3 x4 y4):");
        Point p3 = new Point(sc.nextDouble(), sc.nextDouble());
        Point p4 = new Point(sc.nextDouble(), sc.nextDouble());
        Line line2 = new Line(p3, p4);

        System.out.println("\nLength of Line 1: " + line1.getLength());
        System.out.println("Length of Line 2: " + line2.getLength());

        if (line1.isEqual(line2)) {
            System.out.println("Both lines are equal");
        } else {
            System.out.println("Lines are not equal");
        }

        int result = line1.compareTo(line2);
        if (result == 0) {
            System.out.println("Line 1 is equal to Line 2");
        } else if (result > 0) {
            System.out.println("Line 1 is greater than Line 2");
        } else {
            System.out.println("Line 1 is less than Line 2");
        }

        sc.close();
    }
}