
/**
 * A class for rectangle.
 */
public class Rectangle {
  /** The width of the rectangle. */
  private double width;
  /** The height of the rectangle. */
  private double height;

  /**
   * Constructor for Rectangle class.
   *
   * @param w width of the rectangle.
   * @param h height of the rectangle.
   */
  public Rectangle(final double w, final double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Calculates the area of the rectangle.
   *
   * @return the area of the rectangle, width times height.
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor the scale factor to be multiplied by
   */
  public void scale(final double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Checks if the current rectangle is larger than the other.
   *
   * @param other the other rectangle.
   * @return if the rectangle is larger than the comparison.
   */
  public boolean isLargerThan(final Rectangle other) {
    return area() > other.area();
  }
}
