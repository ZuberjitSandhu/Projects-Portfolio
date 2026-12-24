/**
 * Starter file for Project 2.
 *
 * The stack interface and stack implementations are provided.
 * Your job is to implement the two calculator methods below.
 */
public class Calculator {

    public static String convertToPostfix(String infix) {
        StackInterface<Character> operators = new LinkedStack<>();
        StringBuilder output = new StringBuilder();

        for (int i = 0; i < infix.length(); i++){
            char ch = infix.charAt(i);
            if (Character.isWhitespace(ch)){
                continue;
            }
            if (ch >= 'a' && ch <= 'z'){
                output.append(ch);
            }
            else if (ch == '(') {
                operators.push(ch);
            }
            else if (ch == ')'){
                while(!operators.isEmpty() && operators.peek() != '('){
                    output.append(operators.pop());
                }
                if (!operators.isEmpty()){
                    operators.pop();
                }
            }
            else if(isOperator(ch)){
                while (!operators.isEmpty() && shouldPop(operators.peek(),ch)) {
                    output.append(operators.pop());
                }
                operators.push(ch);
            }
        }
        while (!operators.isEmpty()){
            output.append(operators.pop());
                }
            
        return output.toString();
    }

    public static String evaluatePostfix(String postfix) {
        StackInterface<Integer> numbers = new LinkedStack<>();

        for (int i = 0; i < postfix.length(); i++){
            char ch = postfix.charAt(i);
            if (Character.isWhitespace(ch)){
                continue;
            }
            if (ch >= 'a' && ch <= 'e'){
                numbers.push(ch - 'a' + 2);
            }
            else if (isOperator(ch)){
                int right = numbers.pop();
                int left = numbers.pop();
                int result = 0;

                switch(ch){
                    case '+':
                        result = left + right;
                        break;
                    case '-':
                        result = left - right;
                        break;
                    case '*':
                        result = left * right;
                        break;
                    case '/':
                        result = left / right;
                        break;
                    case '^':
                        result = integerPower(left, right);
                        break;
                }
                numbers.push(result);
            }
        }
        int answer = numbers.pop();
        return String.valueOf(answer);
    }

    private static int integerPower(int base, int exponent){
        int result = 1;
        for (int i = 0; i < exponent; i++){
            result *= base;
        }
        return result;
    }
                    
    private static boolean isOperator(char ch){
        return ch == '+' || ch == '-' || ch == '*'
            || ch == '/' || ch == '^';
    }
    private static int precedence(char operator){
        switch (operator) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            case '^':
                return 3;
            default:
                return 0;
        }
    }
    private static boolean shouldPop(char top, char incoming){
        if (top == '('){
            return false;
        }
        if (incoming == '^'){
            return precedence(top)>precedence(incoming);
        }
        return precedence(top) >= precedence(incoming);
    }
}
