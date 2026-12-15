package ex5;

public class CsvFormatter {

    private static final char DELIMITER = ',';
    private static final char QUOTE = '"';
    private static final String ESCAPED_QUOTE = "\"\"";

    public String formatLine(String[] fields) {
        if (fields.length == 0) {
            return "";
        }

        String[] formattedFields = new String[fields.length];
        for (int i = 0; i < fields.length; i++) {
            formattedFields[i] = formatField(fields[i]);
        }
        return String.join(String.valueOf(DELIMITER), formattedFields);
    }

    public String formatField(String field) {
        if (requiresQuoting(field)) {
            return QUOTE + escapeQuotes(field) + QUOTE;
        }
        return field;
    }

    private boolean requiresQuoting(String field) {
        return field.indexOf(DELIMITER) != -1 || field.indexOf(QUOTE) != -1;
    }

    private String escapeQuotes(String field) {
        return field.replace(String.valueOf(QUOTE), ESCAPED_QUOTE);
    }
}