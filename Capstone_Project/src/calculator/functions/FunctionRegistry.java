package calculator.functions;

import java.util.*;
import java.nio.file.*;

public class FunctionRegistry {

    public static final Map<String, Function> FUNCS = new HashMap<>();

    static {
        // Default functions
        FUNCS.put("sin", x -> Math.sin(Math.toRadians(x)));
        FUNCS.put("cos", x -> Math.cos(Math.toRadians(x)));
        FUNCS.put("tan", x -> Math.tan(Math.toRadians(x)));
        FUNCS.put("log", x -> Math.log10(x));
    }

    // ✅ NEW METHOD
    public static void loadFromFile(String file) throws Exception {
        List<String> lines = Files.readAllLines(Path.of(file));
        Set<String> allowed = new HashSet<>();

        for (String line : lines) {
            allowed.add(line.trim());
        }

        // Keep only allowed functions
        FUNCS.keySet().retainAll(allowed);
    }

    // ✅ Safe accessor
    public static Function get(String name) {
        return FUNCS.get(name);
    }
}
