abstract class Shape {
    abstract void draw();
    abstract void erase();
}

class Circle extends Shape {
    @Override
    void draw() { System.out.println("Drawing Circle"); }
    @Override
    void erase() { System.out.println("Erasing Circle"); }
}

class Triangle extends Shape {
    @Override
    void draw() { System.out.println("Drawing Triangle"); }
    @Override
    void erase() { System.out.println("Erasing Triangle"); }
}

class Square extends Shape {
    @Override
    void draw() { System.out.println("Drawing Square"); }
    @Override
    void erase() { System.out.println("Erasing Square"); }
}

public class Polymorphism {
    public static void main(String[] args) {
        Shape[] shapes = { new Circle(), new Triangle(), new Square() };
        for (Shape s : shapes) {
            s.draw();
            s.erase();
            System.out.println();
        }
    }
}
