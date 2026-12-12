

package Hangmangame;

import javax.swing.*;
import java.awt.*;

public class HangmanGUI extends JFrame {

    private HangmanBackend game = new HangmanBackend();

    private Color purple = new Color(216, 180, 254);

    private JLabel wordLabel = new JLabel("", SwingConstants.CENTER);
    private JLabel attemptsLabel = new JLabel();
    private JLabel difficultyLabel = new JLabel();
    private JLabel messageLabel = new JLabel("First select a category!", SwingConstants.CENTER);

    private JPanel alphabetPanel = new JPanel(new GridLayout(2, 13, 5, 5));
    private StickmanPanel stickmanPanel = new StickmanPanel();

    private JComboBox<String> categoryBox;

    private String selectedCategory = "Fruits";
    private String selectedDifficulty = null;

    public HangmanGUI() {

        setTitle("Hangman Game");
        setSize(700, 680);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.BLACK);
        setLayout(new BorderLayout(10, 10));

        // Top Panel
        JPanel topPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        topPanel.setBackground(Color.BLACK);

        JPanel infoPanel = new JPanel(new GridLayout(1, 3, 5, 5));
        infoPanel.setBackground(Color.BLACK);

        JLabel titleLabel = new JLabel("HANGMAN GAME");
        titleLabel.setForeground(purple);

        infoPanel.add(titleLabel);
        infoPanel.add(difficultyLabel);
        infoPanel.add(attemptsLabel);

        difficultyLabel.setForeground(Color.WHITE);
        attemptsLabel.setForeground(Color.WHITE);

        // Category
        JPanel categoryPanel = new JPanel();
        categoryPanel.setBackground(Color.BLACK);

        JLabel categoryText = new JLabel("Select Category:");
        categoryText.setForeground(Color.WHITE);
        categoryPanel.add(categoryText);

        String[] categories = {
            "Fruits", "Vegetables", "Technologies", "Pakistani Dramas"
        };

        categoryBox = new JComboBox<>(categories);
        categoryBox.setBackground(purple);
        categoryBox.setForeground(Color.BLACK);
        categoryBox.addActionListener(e -> changeCategory());

        categoryPanel.add(categoryBox);

        // Buttons
        JPanel buttonPanel = new JPanel(new GridLayout(1, 4, 5, 5));
        buttonPanel.setBackground(Color.BLACK);

        JButton restartButton = new JButton("Restart Game");
        JButton easyButton = new JButton("Easy");
        JButton mediumButton = new JButton("Medium");
        JButton hardButton = new JButton("Hard");

        JButton[] buttons = {
            restartButton, easyButton, mediumButton, hardButton
        };

        for (JButton b : buttons) {
            b.setBackground(purple);
            b.setForeground(Color.BLACK);
            b.setFocusPainted(false);
        }

        restartButton.addActionListener(e -> restartGame());
        easyButton.addActionListener(e -> startSelectedGame("Easy"));
        mediumButton.addActionListener(e -> startSelectedGame("Medium"));
        hardButton.addActionListener(e -> startSelectedGame("Hard"));

        for (JButton b : buttons) {
            buttonPanel.add(b);
        }

        topPanel.add(infoPanel);
        topPanel.add(categoryPanel);
        topPanel.add(buttonPanel);
        add(topPanel, BorderLayout.NORTH);

        // Center Panel
        wordLabel.setFont(new Font("Arial", Font.BOLD, 30));
        wordLabel.setForeground(purple);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(Color.BLACK);

        stickmanPanel.setBackground(Color.BLACK);
        messageLabel.setForeground(Color.WHITE);

        centerPanel.add(wordLabel, BorderLayout.NORTH);
        centerPanel.add(stickmanPanel, BorderLayout.CENTER);
        centerPanel.add(messageLabel, BorderLayout.SOUTH);

        add(centerPanel, BorderLayout.CENTER);

        // Alphabet Panel
        alphabetPanel.setBackground(Color.BLACK);
        add(alphabetPanel, BorderLayout.SOUTH);

        createAlphabetButtons();
        updateDisplay();

        setVisible(true);
    }

    private void changeCategory() {

        selectedCategory = (String) categoryBox.getSelectedItem();
        selectedDifficulty = null;

        wordLabel.setText("");
        difficultyLabel.setText("Choose a Level");
        attemptsLabel.setText("Wrong Guesses: 0/6");

        messageLabel.setText("Now choose Easy, Medium or Hard!");
        stickmanPanel.setWrongGuesses(0);

        for (Component c : alphabetPanel.getComponents()) {
            c.setEnabled(false);
        }
    }

    private void startSelectedGame(String difficulty) {

        selectedDifficulty = difficulty;
        game.startNewGame(selectedCategory, selectedDifficulty);

        messageLabel.setForeground(Color.WHITE);
        messageLabel.setText("Choose a letter!");

        createAlphabetButtons();
        updateDisplay();
    }

    private void restartGame() {

        if (selectedDifficulty == null) {
            messageLabel.setText("First select a difficulty!");
            return;
        }

        startSelectedGame(selectedDifficulty);
    }

    private void createAlphabetButtons() {

        alphabetPanel.removeAll();

        for (char letter = 'A'; letter <= 'Z'; letter++) {

            JButton button = new JButton(String.valueOf(letter));
            button.setBackground(purple);
            button.setForeground(Color.BLACK);
            button.setFocusPainted(false);

            final char selectedLetter = letter;

            button.addActionListener(e -> {

                boolean correct = game.checkGuess(selectedLetter);
                button.setEnabled(false);
                updateDisplay();

                if (game.isWon()) {
                    revealWord();
                    showResult(true);
                } else if (game.isGameOver()) {
                    revealWord();
                    showResult(false);
                } else if (correct) {
                    int count = game.getLetterTracking().get(selectedLetter);
                    messageLabel.setText("Correct! Appears " + count + " time(s).");
                } else {
                    messageLabel.setText("Wrong! Try another letter.");
                }
            });

            button.setEnabled(selectedDifficulty != null);
            alphabetPanel.add(button);
        }

        alphabetPanel.revalidate();
        alphabetPanel.repaint();
    }

    private void updateDisplay() {

        wordLabel.setText(game.getDisplayedWord());

        attemptsLabel.setText("Wrong Guesses: "
                + game.getWrongGuesses() + "/"
                + game.getMaxAttempts()
                + " (Left: " + game.getRemainingAttempts() + ")");

        if (selectedDifficulty != null) {
            difficultyLabel.setText("Difficulty: " + selectedDifficulty);
        }

        stickmanPanel.setWrongGuesses(game.getWrongGuesses());
    }

    private void showResult(boolean won) {

        String title = won ? "You Won!" : "You Lost!";
        String text = (won ? "Congratulations!" : "Game Over!")
                + "\nCategory: " + selectedCategory
                + "\nDifficulty: " + selectedDifficulty
                + "\nWord: " + game.getSelectedWord()
                + "\n\nPlay again?";

        messageLabel.setForeground(won ? Color.GREEN : Color.RED);
        messageLabel.setText(won ? "YOU WON!" : "YOU LOST!");

        int choice = JOptionPane.showConfirmDialog(
                this, text, title,
                JOptionPane.YES_NO_OPTION,
                won ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {
            restartGame();
        }
    }

    private void revealWord() {

        wordLabel.setText(game.getSelectedWord());

        for (Component c : alphabetPanel.getComponents()) {
            c.setEnabled(false);
        }
    }
}

