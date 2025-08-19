
import javax.swing.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Tile {
    public JButton Button;

    public Tile(Board board) {
        Button = new JButton();
        Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!Button.getText().isEmpty()) {
                    return;
                }

                if (board.IsXTurn) {
                    Button.setText("X");
                    board.IsXTurn = false;
                } else {
                    Button.setText("O");
                    board.IsXTurn = true;
                }

                board.CheckForWinner();
            }
        });
    }

    public String getText() {
        return Button.getText();
    }

    public boolean isEmpty() {
        return Button.getText().isEmpty();
    }
}
