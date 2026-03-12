package algocracy;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainMenu extends JFrame {

    public MainMenu() {
        setTitle("Game Main Menu");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel menuPanel = new JPanel();
        menuPanel.setBackground(Color.BLACK);
        menuPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JButton newGameButton = new JButton("New Game");
        newGameButton.setFont(new Font("Arial", Font.BOLD, 24));
        newGameButton.addActionListener(e -> startGame());

        JButton loadGameButton = new JButton("Load Game(notfunctional)");
        loadGameButton.setFont(new Font("Arial", Font.BOLD, 24));
        loadGameButton.addActionListener(e -> {
            System.out.println("Load Game clicked(notfunctional)");
        });

        JButton quitButton = new JButton("Quit");
        quitButton.setFont(new Font("Arial", Font.BOLD, 24));
        quitButton.addActionListener(e -> System.exit(0));

        gbc.gridx = 0;
        gbc.gridy = 0;
        menuPanel.add(newGameButton, gbc);
        gbc.gridy = 1;
        menuPanel.add(loadGameButton, gbc);
        gbc.gridy = 2;
        menuPanel.add(quitButton, gbc);

        add(menuPanel, BorderLayout.CENTER);
    }

    private void startGame() {
        dispose();
        SwingUtilities.invokeLater(() -> {
            GameWindow gameWindow = new GameWindow();
            gameWindow.setVisible(true);
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainMenu menu = new MainMenu();
            menu.setVisible(true);
        });
    }
}