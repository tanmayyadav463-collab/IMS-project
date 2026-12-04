package ims.project.main;

import java.util.List;

/**
 * Console presentation for the Inventory Management System.
 * Set WIDTH to match the width used when recording the Eclipse Console.
 */
public final class IMS_UI {
    private static final int WIDTH = 80;
    private static final int BOX_WIDTH = 52;

    private IMS_UI() {}

    public static void heading(String title) {
        System.out.println();
        System.out.println(center("=".repeat(BOX_WIDTH)));
        System.out.println(center(title));
        System.out.println(center("=".repeat(BOX_WIDTH)));
    }

    public static void menu(String title, String... options) {
        heading(title);
        for (String option : options) System.out.println(center(option));
        System.out.println(center("-".repeat(BOX_WIDTH)));
    }

    public static void message(String message) {
        System.out.println(center(message));
    }

    public static void records(List<?> records) {
        if (records.isEmpty()) {
            message("No records found.");
            return;
        }
        message("Records found: " + records.size());
        for (Object record : records) message(String.valueOf(record));
    }

    public static String center(String text) {
        int padding = Math.max(0, (WIDTH - text.length()) / 2);
        return " ".repeat(padding) + text;
    }
}
