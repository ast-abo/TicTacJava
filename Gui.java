import javax.swing.*;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Gui {

    static Boolean[] XTurn = { true };

    public static boolean GetXTurn() {
        return XTurn[0];
    }
    
    public static void SetXTurn(boolean value) {
        XTurn[0] = value;
    }

    public static JButton CreateButton() {
        JButton button = new JButton();
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Boolean Clicked = false;
                if (!Clicked) {
                    return;
                }
                boolean test = GetXTurn();
                System.out.println(test);
                Clicked = true;
            }
        });
        return button;
    }

    public static void CreateGui() {
        JFrame Frame = new JFrame("Tic Tac Java");
        Frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Frame.setSize(200, 200);
        Frame.setLayout(new GridLayout(3, 3));

        for (int i = 1; i <= 9; i++) {
            JButton button = CreateButton();
            Frame.add(button);
        }

        Frame.setVisible(true);
    }

    public static void main(String[] args) {
        CreateGui();

    }
}
