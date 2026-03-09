public class Cone extends Shape {
    private double radius;
    private double height;

    public Cone(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    public double surface_area() {
        double slantHeight = Math.sqrt(radius * radius + height * height);
        return Math.PI * radius * radius + Math.PI * radius * slantHeight;
    }

    public double volume() {
        return (1.0 / 3.0) * Math.PI * radius * radius * height;
    }

    public String toString() {
        return "Cone\n" +
               "Radius: " + radius + "\n" +
               "Height: " + height + "\n" +
               "Surface Area: " + surface_area() + "\n" +
               "Volume: " + volume() + "\n";
    }
}
