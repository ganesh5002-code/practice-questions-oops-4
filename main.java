interface Shape {
    double getarea();
}

class Rectangle implements Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double getarea(){
        return width * height;
    }
}

class Circle implements Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double getarea(){
        return Math.PI * radius * radius;
    }
}

class AreaCalculator {
    public double sumareas(Shape[] shapes) {
        double totalArea = 0;
        for (Shape shape : shapes) {
            totalArea += shape.getarea();
        }
        return totalArea;
    }
}

public class main {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[2];
        shapes[0] = new Rectangle(69, 54);
        shapes[1] = new Circle(9);

        AreaCalculator calc = new AreaCalculator();
        double totalArea = calc.sumareas(shapes);
        System.out.println("Total Area of Rectangle and Circle: " + totalArea);
    }
}