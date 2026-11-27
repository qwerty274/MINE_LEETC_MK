class Solution {
   public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        generateAll("", n, n, result);
        return result;
    }

    private void generateAll(String current, int open, int close, List<String> result) {
        // Base case: no more parentheses to add → check validity
        if (open == 0 && close == 0) {
            if (isValid(current)) {
                result.add(current);
            }
            return;
        }

        // Add '(' if we still have open parentheses left
        if (open > 0) {
            generateAll(current + "(", open - 1, close, result);
        }
        // Add ')' if we still have close parentheses left
        if (close > 0) {
            generateAll(current + ")", open, close - 1, result);
        }
    }

    private boolean isValid(String s) {
        int balance = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') balance++;
            else balance--;
            if (balance < 0) return false;
        }
        return balance == 0;
    }
}