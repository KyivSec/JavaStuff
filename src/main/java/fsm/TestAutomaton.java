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
            case "S" -> c == 'T' ? "1" : "S";
            case "1" -> c == 'E' ? "2" : "S";
            case "2" -> c == 'S' ? "3" : "S";
            case "3" -> c == 'T' ? "F" : "S";
            default -> "F";
        };
    }
}
