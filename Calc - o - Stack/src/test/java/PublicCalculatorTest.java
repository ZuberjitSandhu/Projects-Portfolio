import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

// These are the instructor-provided public tests. Leave this file alone.
// Put your own tests in CalculatorTest.java, either as plain assertions or by
// loading your own JSON case file from src/test/resources/.
public class PublicCalculatorTest {
    private static final ExpressionCaseFile CASES = ExpressionCaseFile.load("/public_cases.json");

    private static String normalize(String s) {
        return s.replaceAll("\\s+", "");
    }

    @Test
    void convertBasic() {
        assertEquals(CASES.convert("convertBasic").expected(),
                normalize(Calculator.convertToPostfix(CASES.convert("convertBasic").expression())));
    }

    @Test
    void convertPrecedence() {
        assertEquals(CASES.convert("convertPrecedence").expected(),
                normalize(Calculator.convertToPostfix(CASES.convert("convertPrecedence").expression())));
    }

    @Test
    void convertParentheses() {
        assertEquals(CASES.convert("convertParentheses").expected(),
                normalize(Calculator.convertToPostfix(CASES.convert("convertParentheses").expression())));
    }

    @Test
    void convertNested() {
        assertEquals(CASES.convert("convertNested").expected(),
                normalize(Calculator.convertToPostfix(CASES.convert("convertNested").expression())));
    }

    @Test
    void convertExponent() {
        assertEquals(CASES.convert("convertExponent").expected(),
                normalize(Calculator.convertToPostfix(CASES.convert("convertExponent").expression())));
    }

    @Test
    void convertExponentRightAssoc() {
        assertEquals(CASES.convert("convertExponentRightAssoc").expected(),
                normalize(Calculator.convertToPostfix(CASES.convert("convertExponentRightAssoc").expression())));
    }

    @Test
    void convertInstructor1() {
        assertEquals(CASES.convert("convertInstructor1").expected(),
                normalize(Calculator.convertToPostfix(CASES.convert("convertInstructor1").expression())));
    }

    @Test
    void convertInstructor2() {
        assertEquals(CASES.convert("convertInstructor2").expected(),
                normalize(Calculator.convertToPostfix(CASES.convert("convertInstructor2").expression())));
    }

    @Test
    void evalBasic() {
        assertEquals(CASES.eval("evalBasic").expected(),
                Calculator.evaluatePostfix(CASES.eval("evalBasic").expression()).trim());
    }

    @Test
    void evalLetters1() {
        assertEquals(CASES.eval("evalLetters1").expected(),
                Calculator.evaluatePostfix(CASES.eval("evalLetters1").expression()).trim());
    }

    @Test
    void evalLetters2() {
        assertEquals(CASES.eval("evalLetters2").expected(),
                Calculator.evaluatePostfix(CASES.eval("evalLetters2").expression()).trim());
    }

    @Test
    void evalWhitespace() {
        assertEquals(CASES.eval("evalWhitespace").expected(),
                Calculator.evaluatePostfix(CASES.eval("evalWhitespace").expression()).trim());
    }

    @Test
    void evalExponent() {
        assertEquals(CASES.eval("evalExponent").expected(),
                Calculator.evaluatePostfix(CASES.eval("evalExponent").expression()).trim());
    }

    @Test
    void evalComposite() {
        assertEquals(CASES.eval("evalComposite").expected(),
                Calculator.evaluatePostfix(CASES.eval("evalComposite").expression()).trim());
    }
}
