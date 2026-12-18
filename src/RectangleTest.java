public class RectangleTest {

    public static void main(String[] args) {

        Rectangle r1 = new Rectangle();

        r1.setSize(4, 12);

        Rectangle r2 = new Rectangle(3, 5, 12, 19);

        System.out.println(
                "Rectangle r1:"
                        + "\nx = " + r1.getxPos()
                        + ", y = " + r1.getyPos()
                        + "\nWidth= " + r1.getWidth()
                        + ", height = " + r1.getHeight()
                        + "\nArea= " + r1.area()
                        + ", perimeter= " + r1.perimeter()
                        + "\n\n"
                        +
                        "Rectangle r2:"
                        + "\nx = " + r2.getxPos()
                        + ", y = " + r2.getyPos()
                        + "\nWidth= " + r2.getWidth()
                        + ", height = " + r2.getHeight()
                        + "\nArea= " + r2.area()
                        + ", perimeter= " + r2.perimeter()
                        + "\n\n"
                        + "generated objects: " + Rectangle.getCount()
        );
    }
}
