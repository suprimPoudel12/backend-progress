abstract class Shape {
    abstract double area();
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return 3.14 * radius * radius;

    }

}

class Rectangle extends Shape {
    double width;
    double height;

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;

    }

    @Override
    double area() {
        return width * height;
    }
}

public class AbstractionDemo {
    public static void main(String[] args) {
        Circle c = new Circle(7.7);
        Rectangle r = new Rectangle(2.2, 1.0);
        System.out.println("Area of circle is:" + c.area());
        System.out.println("Area of rectangle is " + r.area());

    }
}