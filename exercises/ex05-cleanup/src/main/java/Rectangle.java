/**
 * Class representing a rectangle.
 */

public class Rectangle {
  /**
   * Class representing a rectangle.
   */
  private double width;
  private double height;

  /**
   * Initialization.
   * 
   * @param width width
   * @param height height
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  
  /**
   * Area of the rectangle.
   */
  public double area() {
    return width * height;
  }

  /**
   * scales the rectangle.
   * 
   * @param factor scaling factor
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Comparison
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}
