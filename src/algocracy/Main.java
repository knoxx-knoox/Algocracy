package algocracy;

import algocracy.MainMenu;
import javax.swing.SwingUtilities;

public class Main {

    private String helpText = "";
    
    public void setHelpText(String text) {
        this.helpText = text;
    }

    public String getHelpText() {
        return helpText;
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainMenu menu = new MainMenu();
            menu.setVisible(true);
        });
    }
}