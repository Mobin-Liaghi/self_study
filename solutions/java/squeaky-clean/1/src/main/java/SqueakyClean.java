import java.util.regex.Pattern;

class SqueakyClean {
    private static final Pattern NON_LETTERS = Pattern.compile("[^a-zA-Z_-]+");

    static String clean(String identifier) {
        String normalized = identifier
            .replace(' ', '_')
            .replace('4', 'a')
            .replace('3', 'e')
            .replace('0', 'o')
            .replace('1', 'l')
            .replace('7', 't');

        normalized = NON_LETTERS.matcher(normalized).replaceAll("");

        if (!normalized.contains("-")) {
            return normalized;
        }

        String[] parts = normalized.split("-", -1);
        StringBuilder result = new StringBuilder(parts[0]);
        for (int i = 1; i < parts.length; i++) {
            if (!parts[i].isEmpty()) {
                result.append(Character.toUpperCase(parts[i].charAt(0)))
                      .append(parts[i].substring(1));
            }
        }
        return result.toString();
    }
}

/*
class SqueakyClean {
    static String clean(String identifier) {
        if (identifier.contains("-")) {
            String[] parts = identifier.split("-");
            identifier = parts[0]
                + parts[1].substring(0,1).toUpperCase()
                + parts[1].substring(1);
        }
        String regex = "[^a-zA-Z_0-9]+";
        return identifier
            .replace(" ", "_")
            .replace("4", "a")
            .replace("3","e")
            .replace("0","o")
            .replace("1","l")
            .replace("7","t")
            .replaceAll(regex, "");
    }
}
*/