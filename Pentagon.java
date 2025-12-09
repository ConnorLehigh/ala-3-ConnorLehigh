/**
 * Pentagon shape class
 */
public class Pentagon extends Shape {
    private double side;

    /**
     * Default constructor
     */
    public Pentagon() {
        super();
        side = 1.0;
    }

    /**
     * Constructor with parameters
     * 
     * @param c color
     * @param s side length
     */
    public Pentagon(String c, double s) {
        super(c);
        side = s;
    }

    /**
     * Gets the side
     * 
     * @return the side
     */
    public double getSide() {
        return side;
    }

    /**
     * Sets the side
     * 
     * @param s new side
     */
    public void setSide(double s) {
        side = s;
    }

    /**
     * Gets the area
     * 
     * @return the area
     */
    public double getArea() {
        return 0.25 * Math.sqrt(5 * (5 + 2 * Math.sqrt(5))) * side * side;
    }

    /**
     * Gets the perimeter
     * 
     * @return the perimeter
     */
    public double getPerimeter() {
        return 5 * side;
    }

    /**
     * Scales the pentagon
     * 
     * @param f the scaling factor
     */
    public void scale(double f) {
        side *= f;
    }

    /**
     * Clones the pentagon
     * 
     * @return a copy of the pentagon
     */
    public Object clone() {
        return new Pentagon(getColor(), side);
    }

    /**
     * Returns string representation
     * 
     * @return string with pentagon info
     */
    public String toString() {
        return super.toString() + String.format("%-22.2f%-10.2f%-10.2f", side, getArea(), getPerimeter());
    }
}