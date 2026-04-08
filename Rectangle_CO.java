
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