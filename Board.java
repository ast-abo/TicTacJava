import javax.swing.*;
import java.awt.GridLayout;

public class Board {
    public boolean IsXTurn = true;
    public Tile[][] Tiles = new Tile[3][3];
    public int Width = 3;
    public int Height = 3;

    public boolean CheckForWinner() {
        boolean Winner = false;

        for (int i = 0; i < Height; i++) {
            if ((Tiles[i][0].getText() == Tiles[i][1].getText()) && (Tiles[i][1].getText() == Tiles[i][2].getText())
                    && !Tiles[i][0].isEmpty()) {
                Winner = true;
            }
            if ((Tiles[0][i].getText() == Tiles[1][i].getText()) && (Tiles[1][i].getText() == Tiles[2][i].getText())
                    && !Tiles[0][i].isEmpty()) {
                Winner = true;
            }
        }

        if ((Tiles[0][0].getText() == Tiles[1][1].getText()) && (Tiles[1][1].getText() == Tiles[2][2].getText())
                && !Tiles[0][0].isEmpty()) {
            Winner = true;
        }

        if ((Tiles[0][2].getText() == Tiles[1][1].getText()) && (Tiles[1][1].getText() == Tiles[2][0].getText())
                && !Tiles[0][2].isEmpty()) {
            Winner = true;
        }

        System.out.println(Winner);
        if (Winner) {
            JOptionPane.showMessageDialog(null, "Player " + (IsXTurn ? "O" : "X") + " wins!");
            // Reset the game or take further action
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    Tiles[i][j].Button.setText("");
                }
            }
            IsXTurn = true; // Reset turn to X
        }

        return Winner;
    }

    public void CreateBoardGui() {
        JFrame Frame = new JFrame("Tic Tac Java");
        Frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Frame.setSize(200, 200);
        Frame.setLayout(new GridLayout(Height, Width));

        for (int i = 0; i < Width; i++) {
            for (int j = 0; j < Height; j++) {
                Tiles[i][j] = new Tile(this);
                Frame.add(Tiles[i][j].Button);
            }
        }

        Frame.setVisible(true);
    }

    public static void main(String[] args) {
        Board Game = new Board();
        Game.CreateBoardGui();
    }
}