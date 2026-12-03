package fsm;

public class TestAutomaton {
    public static String run(String input) {
        String state = "S";
        for (char c : input.toCharArray()) {
            state = next(state, c);
        }
        return state;
    }

    private static String next(String state, char c) {
        return switch (state) {
            case "1" -> c == 'E' ? "2" : restart(c);
            case "2" -> c == 'S' ? "3" : restart(c);
            case "3" -> c == 'T' ? "F" : restart(c);
            case "F" -> "F";
            default -> restart(c);
        };
    }

    private static String restart(char c) {
        return c == 'T' ? "1" : "S";
    }
}
