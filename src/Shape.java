abstract class Shape {
    private String color;
    public Shape(String shape){
        this.color=color;
    }
    public String getColor(){
        return color;
    }
    public abstract double getArea();

    public void PrintInfo (){
        System.out.println("Цвет"+color);
        System.out.println("Площадь"+getArea());
    }
}
