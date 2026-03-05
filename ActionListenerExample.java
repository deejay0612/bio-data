import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
class FocusListenerEx extends JFrame implements FocusListener {
    JTextField tf1;
    JPasswordField ps1;
    FocusListenerEx() {
        JPanel p1 = new JPanel();
        p1.add(new JLabel("Enter User ID:"));
        tf1 = new JTextField(15);
        p1.add(tf1);
        add(p1, "North");
        tf1.setBackground(Color.WHITE);
        JPanel p2 = new JPanel();
        p2.add(new JLabel("Enter Password:"));
        ps1 = new JPasswordField(15);
        p2.add(ps1);
        add(p2, "South");
        tf1.addFocusListener(this);
        ps1.addFocusListener(this);
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    public void focusGained(FocusEvent e) {
        Component c = (Component) e.getSource();
        c.setBackground(new Color(0, 200, 0));
    }
    public void focusLost(FocusEvent e) {
        Component c = (Component) e.getSource();
        c.setBackground(Color.WHITE);
    }
    public static void main(String[] args) {
        new FocusListenerEx();
    }
}