import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class CalculatorTest{
  @Test
  public void testSimpleAdditon() {
    assertEquals("ab+", Calculator.convertToPostfix("a+b"));
  }

  @Test
  public void testOperatorPrecedence(){
    assertEquals("abc*+", Calculator.convertToPostfix("a+b*c"));
  }

  @Test
  public void testExponentAssociativity(){
    assertEquals("abc^^", Calculator.convertToPostfix("a^b^c"));
  }

  @Test
  public void testParentheses(){
    assertEquals("ab+c*",Calculator.convertToPostfix("(a+b)*c"));
  }

  @Test
  public void testAddition(){
    assertEquals("5", Calculator.evaluatePostfix("ab+"));
  }

  @Test
  public void testSubtraction(){
    assertEquals("1", Calculator.evaluatePostfix("dc-"));
  }

  @Test
  public void TestMultiplication(){
    assertEquals("6", Calculator.evaluatePostfix("ab*"));
  }

 

  @Test
  public void TestExponentiation(){
    assertEquals("8", Calculator.evaluatePostfix("ab^"));
  }
}
