package test;
import geometry2d.Circle;
import geometry2d.Rectangle;
import geometry3d.Cylinder;

public class Main {
    public static void main(String[] args) {
        // Тестирование 2D фигур
        Circle circle = new Circle(5.0);
        Rectangle rectangle = new Rectangle(4.0, 6.0);

        System.out.println("=== Тестирование 2D фигур ===");
        circle.Show();
        rectangle.Show();

        // Тестирование цилиндра
        System.out.println("\n=== Тестирование цилиндра ===");
        Cylinder cylinder1 = new Cylinder(circle, 10.0);
        cylinder1.Show();

        Cylinder cylinder2 = new Cylinder(rectangle, 8.0);
        cylinder2.Show();
    }
}