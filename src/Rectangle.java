public class Rectangle  extends Shape{
    protected double width;
    protected double hight;

    public Rectangle(String color, double width, double hight){
        super(color);
    }

    @Override
    public double getArea() {
        return 0;
    }
}
