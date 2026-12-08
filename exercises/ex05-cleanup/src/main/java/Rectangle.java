/**
 * A class for rectangle
 */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Constructor for the Rectangle class.
     * @param w width
     * @param h height
     */
    public Rectangle(double w,double h){
        this.width = w;
        this.height = h;
    }

    /**
     * Calculates the area of the rectangle.
     * @return the area of the rectangle, width times height.
     */
    public double area(){
        return width * height;
    }

    /**
     * Scales the rectangle.
     * @param factor the scale factor to be multiplied by
     */
    public void scale(double factor) {
      width = width * factor;
      height = height * factor;
    }

    /**
     * checks if the current rectangle is larger than the other
     * @param other the other rectangle
     * @return if the rectangle is larger than the comparison
     */
    public boolean isLargerThan(Rectangle other){
        return area() > other.area();
    }
}
