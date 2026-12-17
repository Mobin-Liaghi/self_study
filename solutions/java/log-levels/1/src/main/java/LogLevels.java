public class LogLevels {
    
    public static String message(String logLine) {
        String[] levelAndMessage = logLine.split(":");
        return levelAndMessage[1].trim();
    }

    public static String logLevel(String logLine) {
        String[] levelAndMessage = logLine.split(":");
        String level = levelAndMessage[0];
        return level.substring(1, level.length()-1).toLowerCase();
        
        // return levelAndMessage[0].trim().toLowerCase().substring(1, levelAndMessage.length() - 1);
    }

    public static String reformat(String logLine) {
        return message(logLine) + " (" + logLevel(logLine) + ")";
    }
}
