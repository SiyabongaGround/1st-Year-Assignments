//A program implementing the PtLine Class
//Siyabonga Ground
//16 October 2024

public class PtLine extends VectorObject {
    private int x1;
    private int y1;

    public PtLine(int id, int x, int y, int x1, int y1) {
        super(id, x, y);
        this.x1 = x1;
        this.y1 = y1;
    }

    @Override
    public void draw(char[][] matrix) {
        int dx = Math.abs(x1 - x);
        int dy = Math.abs(y1 - y);
        boolean isSteep = dy > dx;

        // Swap if steep
        if (isSteep) {
            int temp = x; x = y; y = temp;
            temp = x1; x1 = y1; y1 = temp;
        }

        // Ensure left to right drawing
        if (x > x1) {
            int temp = x; x = x1; x1 = temp;
            temp = y; y = y1; y1 = temp;
        }

        dx = x1 - x;
        dy = Math.abs(y1 - y);
        int error = dx / 2;
        int yStep = (y < y1) ? 1 : -1;
        int currentY = y;

        for (int currentX = x; currentX <= x1; currentX++) {
            if (isSteep) {
                if (currentX >= 0 && currentY >= 0 && currentY < matrix.length && currentX < matrix.length) {
                    matrix[currentY][currentX] = '*'; // Use swapped coordinates if steep
                }
            } else {
                if (currentY >= 0 && currentX >= 0 && currentY < matrix.length && currentX < matrix[0].length) {
                    matrix[currentY][currentX] = '*';
                }
            }

            error -= dy;
            if (error < 0) {
                currentY += yStep;
                error += dx;
            }
        }
    }
}
