package algocracy;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GameWindow extends JFrame implements KeyListener {
    private JTextArea display;
    private String currentInput = "";
    private boolean isComputerOutputting = false;
    
    public GameWindow() {
        setTitle("Algocracy");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        display = new JTextArea();
        display.setFont(new Font("Monospaced", Font.PLAIN, 18));
        display.setBackground(Color.BLACK);
        display.setForeground(Color.GREEN);
        display.setEditable(false);
        display.setFocusable(false);
        display.getCaret().setBlinkRate(2);
        display.getCaret().setVisible(true);

        
        display.setCaretColor(Color.GREEN); // Set caret color to green
        JScrollPane scrollPane = new JScrollPane(display);
        add(scrollPane, BorderLayout.CENTER);

        addKeyListener(this);
        setFocusable(true);
        requestFocusInWindow();

        // Ensure the caret is visible
        display.setCaretPosition(display.getDocument().getLength());

        // Initial message without extra new lines
        String initialPrompt = TextManager.getGameText() + "> ";
        typeText(initialPrompt, 5, () -> {
            currentInput = "";
        });
    }

    private void typeText(String text, int delayMillis, Runnable onComplete) {
        isComputerOutputting = true;
        Timer timer = new Timer(delayMillis, null);
        final int[] index = {0};
        timer.addActionListener(e -> {
            if (index[0] < text.length()) {
                display.append(String.valueOf(text.charAt(index[0])));
                display.setCaretPosition(display.getDocument().getLength());
                index[0]++;
            } else {
                ((Timer) e.getSource()).stop();
                isComputerOutputting = false;
                if (onComplete != null) {
                    onComplete.run();
                }
            }
        });
        timer.start();
    }

    private void promptForInput(String prompt) {
        // Only add new line if there's existing content
        if (display.getText().length() > 0 && !display.getText().endsWith("\n")) {
            display.append("\n");
        }
        typeText(prompt, 50, null);
        currentInput = "";
    }

    private void typeOutput(String output, int delayMillis, Runnable postAction) {
        typeText(output, delayMillis, () -> {
            while (!isComputerOutputting){
                promptForInput("> ");
            }
            if (postAction != null) {
                postAction.run();
            }
        });
    }

    private void processInput(String input) {
        try {
            typeOutput("\nProcessing input: " + input, 50, () -> {
                if (input.equals("help")) {
                    HelpWindow display = new HelpWindow();
                    display.setVisible(true);
                } else if (input.equals("close")) {
                    dispose();
                } else if (input.equals("clear")) {
                    display.setText("");
                } else if (input.contains("create "))) {
                    String newFileName = inputl.;
                    file newFile = new file(newFileName,"");
                    TextManager.addFile(newFile);
                    typeOutput("File created: " + newFileName, 50, null);
                } else if (input.equals("list")) {
                    String filesList = TextManager.getFiles();
                    if (filesList.isEmpty()) {
                        typeOutput("No files created yet.", 50, null);
                    } else {
                        typeOutput("Files:\n" + filesList, 50, null);
                    }
                }
            });
        } catch(AWTError e){
            System.out.println("Exeption caught " + e);
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        if (isComputerOutputting) {
            return;
        }

        char c = e.getKeyChar();

        if (c == '\b') {
            if (!currentInput.isEmpty()) {
                currentInput = currentInput.substring(0, currentInput.length() - 1);
                display.setText(display.getText().substring(0, display.getText().length() - 1));
                display.setCaretPosition(display.getDocument().getLength());
            }
            return;
        }

        currentInput += c;
        display.append(String.valueOf(c));
        display.setCaretPosition(display.getDocument().getLength());

        if (c == ';') {
            String inputCommand = currentInput.replace(";", "");
            processInput(inputCommand);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (isComputerOutputting) {
            return;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (isComputerOutputting) {
            return;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameWindow gw = new GameWindow();
            gw.setVisible(true);
        });
    }
}