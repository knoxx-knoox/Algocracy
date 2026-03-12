package algocracy;

import java.util.*;

public class TextManager {
    
    public static ArrayList<file> files = new ArrayList <>();

    private static String helpText = "Help:\n" +
            "Commands should end with a semicolon (;)\n" +
            "Available commands:\n" +
            "help - Show this help window\n" +
            "close - Close current window\n" +
            "clear - Clear the screen\n" +
            "\"add\" - Add text\n" +
            "create - Creates a new file\n";

    private static String gameText = "Welcome, you are tasked to create a algorithm to lead a society\n" +
            "Use ; to end your commands\n" +
            "Use help command to learn how to code\n" +
            "Good luck\n";
    
    public static String getHelpText() {
        return helpText;
    }

    public static void setHelpText(String text) {
        helpText = text;
    }

    public static void addHelpText(String text) {
        helpText += text + "\n";
    }

    public static String getGameText() {
        return gameText;
    }

    public static void setGameText(String text) {
        gameText = text;
    }
    public static String getFiles(){
        StringBuilder fileNames = new StringBuilder();
        for (file f : files) {
            fileNames.append(f.getName()).append("\n");
        }
        return fileNames.toString();
    }
        public static void addFile(file newFile) {
        files.add(newFile);
    }
}