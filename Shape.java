/**
 * Abstract class representing a shape
 */
public abstract class Shape implements Comparable<Shape>, Scalable, Cloneable {
    private String color;

    /**
     * Default constructor
     */
    public Shape() {
        color = "White";
    }

    /**
     * Constructor with color
     * 
     * @param color the color of the shape
     */
    public Shape(String color) {
        this.color = color;
    }

    /**
     * Gets the color
     * 
     * @return the color
     */
    public String getColor() {
        return color;
    }

    /**
     * Sets the color
     * 
     * @param color the new color
     */
    public void setColor(String color) {
        this.color = color;
    }

    /**
     * Returns string representation
     * 
     * @return string with shape info
     */
    public String toString() {
        return String.format("%-12s%-8s", getClass().getSimpleName(), color);
    }

    /**
     * Compares shapes by area
     * 
     * @param s the shape to compare to
     * @return negative if smaller, 0 if equal, positive if larger
     */
    public int compareTo(Shape s) {
        if (this.getArea() < s.getArea()) {
            return -1;
        } else if (this.getArea() > s.getArea()) {
            return 1;
        }
        return 0;
    }

    /**
     * Gets the area
     * 
     * @return the area
     */
    public abstract double getArea();

    /**
     * Gets the perimeter
     * 
     * @return the perimeter
     */
    public abstract double getPerimeter();

    /**
     * Scales the shape
     * 
     * @param f the scaling factor
     */
    public abstract void scale(double f);

    /**
     * Clones the shape
     * 
     * @return a copy of the shape
     */
    public abstract Object clone();
}