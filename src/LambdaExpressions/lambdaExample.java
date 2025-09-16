package LambdaExpressions;

interface Shape{
    void draw();

    default void m1() {
        System.out.println("default method");
    }
}
class Rectangle implements Shape{

    @Override
    public void draw() {
        System.out.println("Rectangle class : draw() ");
    }
}
class Square implements Shape{

    @Override
    public void draw() {
        System.out.println("Square Class : draw()");
    }
}
class Circle implements Shape{

    @Override
    public void draw() {
        System.out.println("Circle class : draw()");
    }
}
//convert oops to functional programming
public class lambdaExample {
    public static void main(String[] args) {
        String str="Hello";

        Shape rectangle = ()-> System.out.println("Rectangle class : draw()");
//        rectangle.draw();

        Shape square = ()-> System.out.println("Square class : draw()");
//        square.draw();

        Shape circle = ()-> System.out.println("Circle class : draw()");
//        circle.draw();

        //how to pass lambda expression to the method
//        print(rectangle);
//        print(square);
//        print(circle);
//        or
        print(()-> System.out.println("Rectangle class : draw()"));
        print(()-> System.out.println("Square class : draw()"));
        print(()-> System.out.println("Circle class : draw()"));
    }

    private static void print(Shape shape){
        shape.draw();
    }
}
