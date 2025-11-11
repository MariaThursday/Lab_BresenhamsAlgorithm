
import java.awt.*;
import java.awt.event.MouseEvent;

public class CirclePanel extends pixelPanel {
    int r;

    CirclePanel(int x0, int y0, int radius, Color color) {
        super(x0, y0, color);
        this.r = radius / cell;
        myCircle();
        matrix[start.x][start.y] = 2;
    }

    void myCircle() {

        //локальные координаты - нужны для рассчета
        int x = 0;
        int y = r;

        // уравнение окружности запишем в виде f(x, y) = x^2 + y^2 - R^2
        //ошибка - промежуточный шаг - точно идём по х и мб по у
        //то есть d = f(x+1, y-1/2) == (x+1)^2 + (y-1/2)^2 - R^2

        int d = 5 / 4 - r;


        octantsPaint(x, y);
        while (x <= y) {
            // всегда увеличиваем х
            x++;
            if (d <= 0)
                // при шаге на восток имеем de = f(x+2, y-(1/2))
                // изменение ошибки при шаге на восток
                d += 2 * x + 3;
            else {
                y--;
                // при шаге на юго-восток имеем dse = f(x+2, y-3/2))
                // изменение ошибки при шаге на юго-восток
                d += 2 * (x - y) + 5;
            }
            octantsPaint(x, y); // рисуем
        }
    }


    // это вообще капец - тут рисунм точки симметрично
    // суть в том, что мы передаем координаты по х и у ,
    //          а потом отрисовываем их в каждой октанте (1/8 плоскости)
    // очень шаткая конструкция - работает исключительно в таком виде
    void octantsPaint(int x, int y) {
        int[][] points = {
                {start.x + x, start.y + y},
                {start.x + x, start.y - y},
                {start.x - x, start.y + y},
                {start.x - x, start.y - y},
                {start.x + y, start.y + x},
                {start.x + y, start.y - x},
                {start.x - y, start.y + x},
                {start.x - y, start.y - x}
        };
        for (int[] point : points) {
            int px = point[0];
            int py = point[1];
            if (px >= 0 && px < matrix.length && py >= 0 && py < matrix[0].length) {
                matrix[px][py] = 1;
            }
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        super.mousePressed(e);
        nullMatrix(start);
        repaint();
        myCircle();

    }

}
