//A program implementing the HLine Class
//Siyabonga Ground
//15 October 2024

public class HLine extends VectorObject {
    private int length; // Corrected to follow naming conventions

    public HLine(int anId, int ax, int ay, int length) {
        super(anId, ax, ay);
        this.length = length; // Constructor initializes length
    }

    @Override
    public void draw(char[][] matrix) {
        for (int i = x; i < x + length; i++) {
            if (y >= 0 && y < matrix.length && i >= 0 && i < matrix[0].length) { // Bounds checking
                matrix[y][i] = '*';
            }
        }
    }
}
