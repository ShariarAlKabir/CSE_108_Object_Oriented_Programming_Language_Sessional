abstract class Figure {
    double d1, d2;

    Figure (double a, double b) {
        this.d1 = a;
        this.d2 = b;
    }

    public abstract double area();
}
class Rectangle extends Figure{
    double l1,l2;
    Rectangle(double a,double b){
        super(a,b);
        this.l1=a;
        this.l2=b;
    }

    @Override
    public double area() {
        return l1*l2;
    }
}
class Triangle extends Figure{
    double hight,depth;
    Triangle(double a,double b){
        super(a,b);
        this.hight=a;
        this.depth=b;
    }
    @Override
    public double area(){
        return 0.5*hight*depth;
    }
}

// your code

public class Practice1 {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(9, 5);
        Triangle t = new Triangle(10, 8);

        Figure ref;

        ref = r;
        System.out.println("Area: " + ref.area());

        ref = t;
        System.out.println("Area: " + ref.area());
    }
}

/* Write the necessary classes to achieve the following output of the main method.

Area: 45.0
Area: 40.0

*/