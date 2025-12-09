import java.util.Arrays;

/**
 * Test program for shapes
 */
public class TestShapes {
    /**
     * Main method
     * 
     * @param args command line arguments
     */
    public static void main(String[] args) {
        Shape[] shapes = new Shape[8];

        shapes[0] = new Circle("Black", 2.5);
        shapes[1] = new Triangle("Green", 6.0, 6.0, 6.0);
        shapes[2] = new Rectangle("Red", 5.0, 3.0);
        shapes[3] = new Pentagon("Yellow", 7.0);

        shapes[4] = (Shape) shapes[0].clone();
        shapes[5] = (Shape) shapes[1].clone();
        shapes[6] = (Shape) shapes[2].clone();
        shapes[7] = (Shape) shapes[3].clone();

        shapes[4].scale(2.0);
        shapes[5].setColor("Orange");
        ((Rectangle) shapes[6]).setLength(10.0);
        ((Pentagon) shapes[7]).setSide(4.0);

        System.out.println("Before sorting");
        System.out.printf("%-12s %-8s %-22s %-10s %-10s\n", "Shape", "Color", "Dimensions", "Area", "Perimeter");
        for (Shape s : shapes) {
            System.out.println(s);
        }

        Arrays.sort(shapes);

        System.out.println("\nAfter sorting");
        System.out.printf("%-12s %-8s %-22s %-10s %-10s\n", "Shape", "Color", "Dimensions", "Area", "Perimeter");
        for (Shape s : shapes) {
            System.out.println(s);
        }

        System.out.printf("\nAverage Perimeter = %.2f\n", getAveragePerimeter(shapes));
    }

    /**
     * Gets the average perimeter of shapes
     * 
     * @param list array of shapes
     * @return average perimeter
     */
    public static double getAveragePerimeter(Shape[] list) {
        double sum = 0;
        for (Shape s : list) {
            sum += s.getPerimeter();
        }
        return sum / list.length;
    }
}