import javax.swing.*;
import java.awt.FlowLayout;

public class Main extends JFrame {
    private final JLabel label1;
    private final JLabel label2;
    private final JLabel label3;

    public Main(){
        super("Testing Label");
        setLayout(new FlowLayout());
        label1 = new JLabel();
        label1.setToolTipText("Label 1 with text");
        add(label1);

        Icon butterfly = new ImageIcon(getClass().getResource("Screenshot_16-11-2025_104022_.jpeg"));

        label2 = new JLabel("Label with text and Icon", butterfly, SwingConstants.LEFT);

        label2.setToolTipText("This is label 2");
        add(label2);

        label3 = new JLabel();
        label3.setToolTipText("Label with Icon and text at the bottom");
        label3.setIcon(butterfly);
        label3.setHorizontalTextPosition(SwingConstants.CENTER);
        label3.setVerticalTextPosition(SwingConstants.BOTTOM);
        label3.setToolTipText("This is label 3");
        add(label3);
    }

    public static void main(String[] args){
       Main main = new Main();
       main.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       main.setSize(260,180);
       main.setVisible(true);
    }
}