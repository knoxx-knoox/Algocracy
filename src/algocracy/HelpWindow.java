package algocracy;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HelpWindow extends JFrame implements KeyListener {
    private JTextArea display;
    private String currentInput = "";
    private boolean isComputerOutputting = false;
    
    public HelpWindow() {
        setTitle("Help");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        
        display = new JTextArea();
        display.setFont(new Font("Monospaced", Font.PLAIN, 16));
        display.setBackground(Color.BLACK);
        display.setForeground(Color.GREEN);
        display.setEditable(false);
        display.setFocusable(false);
        display.getCaret().setVisible(true);
        display.getCaret().setBlinkRate(2);

        
        display.setCaretColor(Color.GREEN);
        JScrollPane scrollPane = new JScrollPane(display);
        add(scrollPane);
        
        addKeyListener(this);
        setFocusable(true);
        requestFocusInWindow();

        
        display.setCaretPosition(display.getDocument().getLength());

        
        // Display the help text with typewriter effect
        String helpText = TextManager.getHelpText();
        typeText(helpText + "> ", 5, () -> {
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
        if (display.getText().length() > 0 && !display.getText().endsWith("\n")) {
            display.append("\n");
        }
        typeText(prompt, 50, null);
        currentInput = "";
    }

    private void typeOutput(String output, int delayMillis, Runnable postAction) {   
        typeText(output, delayMillis, () -> {
            promptForInput("");
            if (postAction != null) {
                postAction.run();
            }
        });
    }

    private void processInput(String input) {
        try {
            typeOutput("\nProcessing input: " + input, 50, () -> {
                if (input.equals("help")) {
                    HelpWindow helpWindow = new HelpWindow();
                    helpWindow.setVisible(true);
                } else if (input.equals("close")) {
                    dispose();
                } else if (input.equals("clear")) {
                    display.setText("> ");
                } else if (input.startsWith("\"add\"")) {
                    String[] parts = input.split("");
                    if (parts.length > 1) {
                        String textToAdd = input.substring(6);
                        TextManager.addHelpText(textToAdd);
                        String initialHelpPrompt = TextManager.getHelpText() + "> ";
                        typeText(initialHelpPrompt,5 ,() -> {
                                currentInput = "";
                        });
                    }
                }
            });
        } catch (AWTError e){
            System.out.println("Exeption caught "+ e);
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
}