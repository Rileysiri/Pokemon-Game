//Lets see if this works
package main;

import javax.swing.JFrame;

public class Main {
    public static void main(String [] args) {
        JFrame window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setTitle("Pokemon");

        GamePanel gamePanel = new GamePanel();
        window.add(gamePanel);

        window.pack();

        //null puts it in the center of the screen
        window.setLocationRelativeTo(null);
        window.setVisible(true);

        gamePanel.startGameThread();
    }
}
