import javax.swing.*;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToe {

    public boolean IsXTurn = true;

    public void actionPerformed(ActionEvent e) {

    }

    public JButton CreateButton() {
        JButton Button = new JButton();
        Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!Button.getText().isEmpty()) {
                    return;
                }

                if (IsXTurn) {
                    Button.setText("X");
                    IsXTurn = false;
                } else {
                    Button.setText("O");
                    IsXTurn = true;
                }
            }
        });
        return Button;
    }



    public void CreateGui() {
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
        TicTacToe Game = new TicTacToe();
        Game.CreateGui();
    }
}
