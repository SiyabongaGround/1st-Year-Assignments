//A program implementing the VLine Class
//Siyabonga Ground
//16 October 2024

public class VLine extends VectorObject {
    private int yLength; // Corrected to follow naming conventions

    public VLine(int anId, int ax, int ay, int yLength) {
        super(anId, ax, ay);
        this.yLength = yLength; // Constructor initializes length
    }

    @Override
    public void draw(char[][] matrix) {
        for (int i = y; i < y + yLength; i++) {
            if (i < matrix.length && x >= 0 && x < matrix[0].length) { // Bounds checking
                matrix[i][x] = '*';
            }
        }
    }
}
