public class ShapeArray {
    public static void main(String[] args) {
        Sphere sphere = new Sphere(2.5);
        Cylinder cylinder = new Cylinder(2.0, 8.0);
        Cone cone = new Cone(5.0, 9.0);

        Shape[] shapeArray = {sphere, cylinder, cone};

        for (Shape shape : shapeArray) {
            System.out.println(shape.toString());
        }
    }
}
