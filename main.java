import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class main extends JFrame {

    main() {
        super("lab_2");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);

        JPanel mainPanel = setPanel(true);
        JPanel linePanel = new LinePanel(80, 100, 600, 700, Color.BLUE);
        setPanel(linePanel, false);
        JPanel circlePanel = new CirclePanel(400, 400, 300, Color.MAGENTA);
        setPanel(circlePanel, false);

        // mainPanel:
        //
        // navigation_buttons
        JButton lineButton = new JButton("Line");
        JButton circleButton = new JButton("Circle");

        setNavigationButton(lineButton, 200, 400, mainPanel, linePanel, mainPanel);
        setNavigationButton(circleButton, 700, 400, mainPanel, circlePanel, mainPanel);


        // decorations
        String [] text = {"Лабораторная работа №2", "Прямая и окружность по алгоритму Брезенхема"};
        int textY = 30;
        for (String text_i: text ){
            JLabel title= new JLabel(text_i);
            title.setBounds(200, textY, 800, 40);
            title.setFont(new Font(Font.MONOSPACED, Font.BOLD, 30));
            mainPanel.add(title);
            textY += 50;
        }

        JLabel icon = new JLabel(new ImageIcon("src/image/icon2.jpg"));
        icon.setBounds(400, 50, 300, 300);
        mainPanel.add(icon);
        icon.setVisible(true);


        // LinePanel and CirclePanel:
        //
        // navigation_buttons
        JButton backButton_line = new JButton("go to menu");
        setNavigationButton(backButton_line, 900, 50, linePanel, mainPanel, linePanel);

        JButton backButton_circle = new JButton("go to menu");
        setNavigationButton(backButton_circle, 900, 50, circlePanel, mainPanel, circlePanel);


        setVisible(true);
    }

    // functions

    public JPanel setPanel(boolean isVisible) {
        JPanel panel = new JPanel();
        panel.setBounds(0, 0, 1200, 800);
        panel.setLayout(null);
        panel.setBackground(Color.white);
        panel.setOpaque(true);
        panel.setVisible(isVisible);
        add(panel);
        return panel;
    }

    void setPanel(JPanel panel, boolean isVisible) {
        panel.setBounds(0, 0, 1200, 800);
        panel.setLayout(null);
        panel.setBackground(Color.white);
        panel.setOpaque(true);
        panel.setVisible(isVisible);
        add(panel);
    }


    public void setNavigationButton(JButton button, int x, int y, JPanel from, JPanel to, JPanel where) {
        button.setBounds(x, y, 200, 40);
        where.add(button);
        button.setVisible(true);
        button.addActionListener((ActionEvent e) -> {
            from.setVisible(false);
            to.setVisible(true);
        });
        button.setBackground(Color.WHITE);
        button.setFont(Font.getFont(Font.SERIF));
    }

    public static void main(String[] args) {
        new main();
    }

}


