/**
 * Triangle shape class
 */
public class Triangle extends Shape {
    private double side1;
    private double side2;
    private double side3;

    /**
     * Default constructor
     */
    public Triangle() {
        super();
        side1 = side2 = side3 = 1.0;
    }

    /**
     * Constructor with parameters
     * 
     * @param c  color
     * @param s1 first side
     * @param s2 second side
     * @param s3 third side
     */
    public Triangle(String c, double s1, double s2, double s3) {
        super(c);
        side1 = s1;
        side2 = s2;
        side3 = s3;
    }

    /**
     * Gets side1
     * 
     * @return side1
     */
    public double getSide1() {
        return side1;
    }

    /**
     * Sets side1
     * 
     * @param s1 new value
     */
    public void setSide1(double s1) {
        side1 = s1;
    }

    /**
     * Gets side2
     * 
     * @return side2
     */
    public double getSide2() {
        return side2;
    }

    /**
     * Sets side2
     * 
     * @param s2 new value
     */
    public void setSide2(double s2) {
        side2 = s2;
    }

    /**
     * Gets side3
     * 
     * @return side3
     */
    public double getSide3() {
        return side3;
    }

    /**
     * Sets side3
     * 
     * @param s3 new value
     */
    public void setSide3(double s3) {
        side3 = s3;
    }

    /**
     * Gets the area
     * 
     * @return the area
     */
    public double getArea() {
        double p = (side1 + side2 + side3) / 2;
        return Math.sqrt(p * (p - side1) * (p - side2) * (p - side3));
    }

    /**
     * Gets the perimeter
     * 
     * @return the perimeter
     */
    public double getPerimeter() {
        return side1 + side2 + side3;
    }

    /**
     * Scales the triangle
     * 
     * @param f the scaling factor
     */
    public void scale(double f) {
        side1 *= f;
        side2 *= f;
        side3 *= f;
    }

    /**
     * Clones the triangle
     * 
     * @return a copy of the triangle
     */
    public Object clone() {
        return new Triangle(getColor(), side1, side2, side3);
    }

    /**
     * Returns string representation
     * 
     * @return string with triangle info
     */
    public String toString() {
        return super.toString()
                + String.format("%-6.2f%-6.2f%-10.2f%-10.2f%-10.2f", side1, side2, side3, getArea(), getPerimeter());
    }
}