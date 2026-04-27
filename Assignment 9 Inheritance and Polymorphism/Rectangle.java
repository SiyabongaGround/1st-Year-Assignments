//A program implementing the rectangle class
//Siyabonga Ground
//15 October 2024

public class Rectangle extends VectorObject {
    private int width; // Corrected naming
    private int height; // Corrected naming

    public Rectangle(int anId, int ax, int ay, int width, int height) {
        super(anId, ax, ay);
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw(char[][] matrix) {
        for (int i = y; i < y + height; i++) {
            for (int j = x; j < x + width; j++) {
                if (i < matrix.length && j < matrix[0].length && i >= 0 && j >= 0) { // Bounds checking
                    matrix[i][j] = '*';
                }
            }
        }
    }
}
