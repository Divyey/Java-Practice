
public class Rectangle {

    static int count;

    private int xPos, yPos, width, height;

    // Constructor 1
    Rectangle() {
        count++;
    }

    // Constructor 2
    Rectangle(int x, int y, int w, int h) {
        setPosition(x, y);
        setSize(w, h);
        count++;
    }

    // Static method
    static int getCount() {
        return count;
    }

    // Getter methods
    int getxPos() {
        return xPos;
    }

    int getyPos() {
        return yPos;
    }

    int getHeight() {
        return height;
    }

    int getWidth() {
        return width;
    }

    // Setter methods
    void setPosition(int x, int y) {
        xPos = x;
        yPos = y;
    }

    void setSize(int w, int h) {
        width = w;
        height = h;
    }

    // Calculate area
    int area() {
        return width * height;
    }

    // Calculate perimeter
    int perimeter() {
        return 2 * (width + height);
    }
}
