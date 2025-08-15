import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Gui {
    public void main() {
        JFrame Frame = new JFrame("Tic Tac Java");
        Frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Frame.setSize(200, 200);

        JPanel Panel = new JPanel();
        JCheckBox Checkbox = new JCheckBox();

        Frame.add(Panel);
        Frame.add(Checkbox);

        Frame.setVisible(true);
    }
}
