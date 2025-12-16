package calculator.exception;

import java.io.*;

public class Error_logger {
    public static void log(String msg) {
        try (FileWriter fw = new FileWriter("errors.log", true)) {
            fw.write(msg + System.lineSeparator());
        } catch (IOException ignored) {}
    }
}
