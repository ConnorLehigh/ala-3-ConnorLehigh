/**
 * Rectangle shape class
 */
public class Rectangle extends Shape {
    private double length;
    private double width;

    /**
     * Default constructor
     */
    public Rectangle() {
        super();
        length = width = 1.0;
    }

    /**
     * Constructor with parameters
     * 
     * @param c color
     * @param l length
     * @param w width
     */
    public Rectangle(String c, double l, double w) {
        super(c);
        length = l;
        width = w;
    }

    /**
     * Gets the length
     * 
     * @return the length
     */
    public double getLength() {
        return length;
    }

    /**
     * Sets the length
     * 
     * @param l new length
     */
    public void setLength(double l) {
        length = l;
    }

    /**
     * Gets the width
     * 
     * @return the width
     */
    public double getWidth() {
        return width;
    }

    /**
     * Sets the width
     * 
     * @param w new width
     */
    public void setWidth(double w) {
        width = w;
    }

    /**
     * Gets the area
     * 
     * @return the area
     */
    public double getArea() {
        return length * width;
    }

    /**
     * Gets the perimeter
     * 
     * @return the perimeter
     */
    public double getPerimeter() {
        return 2 * (length + width);
    }

    /**
     * Scales the rectangle
     * 
     * @param f the scaling factor
     */
    public void scale(double f) {
        length *= f;
        width *= f;
    }

    /**
     * Clones the rectangle
     * 
     * @return a copy of the rectangle
     */
    public Object clone() {
        return new Rectangle(getColor(), length, width);
    }

    /**
     * Returns string representation
     * 
     * @return string with rectangle info
     */
    public String toString() {
        return super.toString()
                + String.format("%-6.2f%-16.2f%-10.2f%-10.2f", length, width, getArea(), getPerimeter());
    }
}