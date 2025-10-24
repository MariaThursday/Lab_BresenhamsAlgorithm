import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class pixelPanel extends JPanel implements MouseListener {
    int cell = 5;
    protected int[][] matrix;
    Point start;
    Color color;

    //
    public pixelPanel(int x0, int y0, Color color) {
        this.start = new Point(y0 / cell, x0 / cell);
        this.color = color;
        matrix = new int[(800 / cell)][(800 / cell)];
        setMatrix();    // начальное значение матрицы
        matrix[start.x][start.y] = 2;   // бозначим начал точку
        addMouseListener(this);
    }

    // начальный вид матрицы
    void setMatrix() {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                matrix[i][j] = 0;
            }
        }
    }

    //вид матрицы
    Color getColor(int i, int j) {

        switch (matrix[i][j]) {
            case 3: //finish pixel
                return Color.cyan;
            case 2: //start pixel
                return Color.green;
            case 1:
                return color;
            case 0:
                return Color.WHITE;
        }
        return Color.WHITE;
    }

    @Override
    public void paint(Graphics g) {
        g.fillRect(0, 0, getWidth(), getHeight());
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                g.setColor(getColor(i, j));
                g.fillRect(i * cell, j * cell, cell, cell);
            }
        }
    }

    void nullMatrix(Point strt){
        for(int i = 0;i<matrix.length; i++){
            for(int j = 0;j<matrix.length; j++){
                if ((i == strt.x && j == strt.y))
                    matrix[i][j] = 1;
                else matrix[i][j] = 0;
            }
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        int I = getMousePosition().x/cell;
        int J = getMousePosition().y/cell;
        start = new Point(I, J);
    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}
