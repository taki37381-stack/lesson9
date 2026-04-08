class Rectangle_CO {

    double width = 1;
    double height = 1;

    Rectangle_CO() {
    }

    Rectangle_CO(double w, double h) {
        width = w;
        height = h;
    }

    double getArea() {
        return width * height;
    }

    double getPerimeter() {
        return 2 * (width + height);
    }
}

public class CO_Chapter9_Assignment1 {

    public static void main(String[] args) {

        Rectangle_CO rectangle1 = new Rectangle_CO(4, 40);
        Rectangle_CO rectangle2 = new Rectangle_CO(3.5, 35.9);

        System.out.println("Rectangle 1:");
        System.out.println("Width: " + rectangle1.width);
        System.out.println("Height: " + rectangle1.height);
        System.out.println("Area: " + rectangle1.getArea());
        System.out.println("Perimeter: " + rectangle1.getPerimeter());

        System.out.println();

        System.out.println("Rectangle 2:");
        System.out.println("Width: " + rectangle2.width);
        System.out.println("Height: " + rectangle2.height);
        System.out.println("Area: " + rectangle2.getArea());
        System.out.println("Perimeter: " + rectangle2.getPerimeter());
    }
}