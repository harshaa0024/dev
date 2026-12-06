package Main;
interface Shape {
    void draw();
}

class Circle implements Shape {

    public void draw() {
        System.out.println("Drawing Circle");
    }
}

class Rectangle implements Shape {

    public void draw() {
        System.out.println("Drawing Rectangle");
    }
}

class RoundedCircle implements Shape {

    public void draw() {
        System.out.println("Drawing Rounded Circle");
    }
}

class RoundedRectangle implements Shape {

    public void draw() {
        System.out.println("Drawing Rounded Rectangle");
    }
}

interface ShapeFactory {

    Shape createCircle();

    Shape createRectangle();
}

class NormalShapeFactory implements ShapeFactory {

    public Shape createCircle() {
        return new Circle();
    }

    public Shape createRectangle() {
        return new Rectangle();
    }
}

class RoundedShapeFactory implements ShapeFactory {

    public Shape createCircle() {
        return new RoundedCircle();
    }

    public Shape createRectangle() {
        return new RoundedRectangle();
    }
}

public class AbstractFactoryDemo{

    public static void main(String[] args) {

        ShapeFactory factory =
            new NormalShapeFactory();

        Shape circle = factory.createCircle();
        Shape rectangle = factory.createRectangle();

        circle.draw();
        rectangle.draw();

        factory = new RoundedShapeFactory();

        Shape roundedCircle = factory.createCircle();
        Shape roundedRectangle =
            factory.createRectangle();

        roundedCircle.draw();
        roundedRectangle.draw();
    }
}