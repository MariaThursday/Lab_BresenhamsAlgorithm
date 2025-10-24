import java.awt.*;
import java.awt.event.MouseEvent;

public class LinePanel extends pixelPanel {
    Point finish;

    //вызываем конструкт базового класса
    LinePanel(int x0, int y0, int xn, int yn, Color color) {
        super(x0, y0, color);
        finish = new Point(xn / cell, yn / cell);
        matrix[finish.x][finish.y] = 3;    //обозначим конечн точку
        myLine();

    }

    //определяем, какой пиксель закрасить в след раз
    void myLine() {

        int deltaY = finish.y - start.y;
        int deltaX = finish.x - start.x;
        Point current = start;  // промежуточная точка
        int err = deltaX - deltaY;  //вводим понятие ошибки - здесь это разность изменений у и x


        //цикл бесконечный, пока не дойдём до искомой точки
        while ((current.x != finish.x) || (current.y != finish.y)) {

            int e2 = err * 2;   //двойная ошибка - нужна, чтобы избежать дробей

            matrix[current.x][current.y] = 1;   //помечаем текущую точку 1 - она окрасится в синий

            if (e2 > -1 * deltaY) {
                err -= deltaY;
                current.x++;
            }
            if (e2 < deltaX) {
                err += deltaX;
                current.y++;
            }

        }

    }

    void nullMatrix(Point strt, Point fnsh){
        super.nullMatrix(strt);
        for(int i = 0;i<matrix.length; i++){
            for(int j = 0;j<matrix.length; j++){
                if (i == fnsh.x && j == fnsh.y)
                    matrix[i][j] = 1;
            }
        }
    }



    @Override
    public void mousePressed(MouseEvent e) {
        super.mousePressed(e);
        nullMatrix(start, finish);
        myLine();
        repaint();
    }


    /*@Override
    public void mouseClicked(MouseEvent e) {
    }

    // todo: хочу сделать так, чтобы при нажалии мышкой прямая строилась от точки старта до точки нажатия
    @Override
    public void mousePressed(MouseEvent e) {
        int i = e.getY() / cell;
        int j = e.getX() / cell;
        if (e.getButton() == MouseEvent.BUTTON1)
            start = new Point(i, j);
        else
            finish = new Point(i, j);
        new LinePanel(start.x, start.y, finish.x, finish.y, color);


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

    void showInfo(Point current, int err, int e2, int iterations) {
        System.out.println(iterations + " iteration:");
        System.out.println("currentX = " + current.getX());
        System.out.println("currentY = " + current.getY());
        System.out.println("err = " + err);
        System.out.println("e2 = " + e2);
        System.out.println();
    }*/
}
