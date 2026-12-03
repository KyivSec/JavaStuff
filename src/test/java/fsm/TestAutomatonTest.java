package fsm;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TestAutomatonTest {
    @ParameterizedTest
    @CsvSource({
            "'', S",
            "abc, S",
            "T, 1",
            "TE, 2",
            "TES, 3",
            "TEST, F",
            "abcTESTabc, F",
            "abcTES, 3",
            "TESTTEST, F",
            "TESTabc, F",
            "abcTEST, F",
            "TX, S",
            "TEX, S",
            "TESX, S",
            "test, S",
            "T E S T, 1"
    })
    void run(String input, String expected) {
        assertEquals(expected, TestAutomaton.run(input));
    }

    @ParameterizedTest
    @CsvSource({
            "TTEST",
            "TETEST",
            "TESTEST",
            "abcTTEST",
            "TETTEST",
            "TTETEST"
    })
    void runWithRepeatedT(String input) {
        assertEquals("F", TestAutomaton.run(input));
    }
}
