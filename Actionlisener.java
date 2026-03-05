import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ActionListenerExample extends JFrame implements KeyListener {
    Label lb;
    TextArea ta;

    public ActionListenerExample() {
        setTitle("Key Event Example");
        setSize(400, 300);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        lb = new Label("Press a key");
        ta = new TextArea(5, 30);
        ta.addKeyListener(this);
        add(lb);
        add(ta);
        setVisible(true);
    }
    @Override
    public void keyPressed(KeyEvent e) {
        lb.setText("Key Pressed");
    }

    @Override
    public void keyReleased(KeyEvent e) {
        lb.setText("Key Released");
    }

    @Override
    public void keyTyped(KeyEvent e) {
        lb.setText("Key Typed");
    }
    public static void main(String[] args) {
        new ActionListenerExample();
    }
}