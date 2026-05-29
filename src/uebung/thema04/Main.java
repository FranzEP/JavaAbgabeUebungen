package uebung.thema04;

class NotNull {

    // Die Annotation @SafeVarargs unterdrückt Warnungen bezüglich generischer Varargs.
    @SafeVarargs
    public static <T> T notNull(T... args) {
        for (T arg : args) {
            if (arg != null) {
                return arg;
            }
        }
        return null;
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Test 1: " + NotNull.notNull("abc", null, "xyz")); // Erwartet: abc
        System.out.println("Test 2: " + NotNull.notNull(null, 123, null));    // Erwartet: 123
        System.out.println("Test 3: " + NotNull.notNull());                   // Erwartet: null
    }
}