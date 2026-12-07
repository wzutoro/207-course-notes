/**
 * Class representing a rectangle.
 */

public class Rectangle {
  /**
   * Class representing a rectangle.
   */
  private double width;
  private double height;

  public Rectangle(double w, double h) {
    /**
     * Initialization
     */
    this.width = w;
    this.height = h;
  }

  public double area() {
    /**
     * Area of the rectangle
     */
    return width * height;
  }

  /**
   * scales the rectangle
   * @param factor
   */
  public void scale(double factor) {
    /**
     * Scale the rectangle
     */
    width = width * factor;
    height = height * factor;
  }

  public boolean isLargerThan(Rectangle other){
    /**
     * Comparison
     */
    if(area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}
