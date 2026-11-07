package Practice4;

public class Task1 {

    static void printInfo(Triangle t) {
        System.out.println(t);
        System.out.printf("a = %.2f, b = %.2f, c = %.2f%n", t.getA(), t.getB(), t.getC());
        System.out.printf("Периметр = %.2f%n", t.getPerimeter());
        System.out.printf("Площадь = %.2f%n", t.getArea());
        System.out.println();
    }

    public static void main(String[] args) {
        Triangle t1 = new Triangle(0, 0, 3, 0, 0, 4);
        Triangle t2 = new Triangle(-1, 2, 4, 5, 2, -3);
        printInfo(t1);
        printInfo(t2);

        // вершины совпадают
        try {
            Triangle t3 = new Triangle(1, 1, 1, 1, 5, 2);
            printInfo(t3);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // точки на одной прямой
        try {
            Triangle t4 = new Triangle(0, 0, 2, 2, 5, 5);
            printInfo(t4);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}

class Triangle {

    private double x1, y1;
    private double x2, y2;
    private double x3, y3;

    public Triangle(double x1, double y1, double x2, double y2, double x3, double y3) {
        // если площадь по координатам равна нулю, то вершины совпадают или лежат на одной прямой
        double s = (x2 - x1) * (y3 - y1) - (x3 - x1) * (y2 - y1);
        if (Math.abs(s) < 1e-9) {
            throw new IllegalArgumentException("Вырожденный треугольник");
        }
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.x3 = x3;
        this.y3 = y3;
    }

    private double length(double xa, double ya, double xb, double yb) {
        return Math.sqrt(Math.pow(xb - xa, 2) + Math.pow(yb - ya, 2));
    }

    public double getA() {
        return length(x1, y1, x2, y2);
    }

    public double getB() {
        return length(x2, y2, x3, y3);
    }

    public double getC() {
        return length(x3, y3, x1, y1);
    }

    public double getPerimeter() {
        return getA() + getB() + getC();
    }

    // формула Герона
    public double getArea() {
        double p = getPerimeter() / 2;
        return Math.sqrt(p * (p - getA()) * (p - getB()) * (p - getC()));
    }

    @Override
    public String toString() {
        return "Треугольник (" + x1 + "; " + y1 + "), (" + x2 + "; " + y2 + "), (" + x3 + "; " + y3 + ")";
    }
}
