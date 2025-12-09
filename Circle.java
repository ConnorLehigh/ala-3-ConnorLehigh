/**
 * Circle shape class
 */
public class Circle extends Shape {
    private double radius;

    /**
     * Default constructor
     */
    public Circle() {
        super();
        radius = 1.0;
    }

    /**
     * Constructor with parameters
     * 
     * @param c color
     * @param r radius
     */
    public Circle(String c, double r) {
        super(c);
        radius = r;
    }

    /**
     * Gets the radius
     * 
     * @return the radius
     */
    public double getRadius() {
        return radius;
    }

    /**
     * Sets the radius
     * 
     * @param r the new radius
     */
    public void setRadius(double r) {
        radius = r;
    }

    /**
     * Gets the area
     * 
     * @return the area
     */
    public double getArea() {
        return Math.PI * radius * radius;
    }

    /**
     * Gets the perimeter
     * 
     * @return the perimeter
     */
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    /**
     * Scales the circle
     * 
     * @param f the scaling factor
     */
    public void scale(double f) {
        radius *= f;
    }

    /**
     * Clones the circle
     * 
     * @return a copy of the circle
     */
    public Object clone() {
        return new Circle(getColor(), radius);
    }

    /**
     * Returns string representation
     * 
     * @return string with circle info
     */
    public String toString() {
        return super.toString() + String.format("%-22.2f%-10.2f%-10.2f", radius, getArea(), getPerimeter());
    }
}