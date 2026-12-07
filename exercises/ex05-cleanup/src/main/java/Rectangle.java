/** Rectangle object. */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructs a rectangle object, with specific dimensions.
   *
   * @param w width of the rectangle.
   * @param h height of the rectangle.
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Computes the area of the rectangle.
   *
   * @return are of the rectangle.
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor scalar scale factor;
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Compares the size of the rectangle to size of some other rectangle.
   *
   * @param other rectangle the comparison will be made with.
   * @return whether this rectangle is larger than the other.
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}
