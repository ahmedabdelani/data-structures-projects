import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class frist {

    public static void main(String[] args) {
        Scanner ahmed = new Scanner(System.in);
List<Shape> shapes= new ArrayList<>() ;

shapes.add(new Circle(4));
shapes.add(new Rectangle(8,4));+


shapes.forEach(s ->System.out.println(s.getAryea()));
    }
}
abstract class Shape
{
abstract double getAryea();
}

class Circle extends Shape
 {
    public double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getAryea()
    {
        return radius*Math.PI*radius;
    }

}

class Rectangle extends Shape{

    public double width;
    public double height;
    
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getAryea()
    {
        return width*height;
    }
}