package GUIClasses;

public class BasicCalculatorGUI {

    //takes a equation string and returns it fully calculated
    public String calculate(String eq) {
        while (containsOperator(eq)) {
            int first = indexOfFirstOrderOperator(eq);
            int prev = indexOfPrevOperator(eq, first);
            int next = indexOfNextOperator(eq, first);
            eq = simplify(eq, prev, first, next);
        }
        return String.format("%1$3.2f", Double.parseDouble(eq));
    }

    //checks if eq still contains an operator
    boolean containsOperator(String eq) {
        if ((eq.contains("+") ||
                eq.contains("-") ||
                eq.contains("*") ||
                eq.contains("/") ||
                eq.contains("^"))) {
            return true;
        }
        return false;
    }

    //finds the index of the first operator in pemdas order
    int indexOfFirstOrderOperator(String eq) {
        int indexPow = eq.indexOf("^");
        int indexMul = eq.indexOf("*");
        int indexDiv = eq.indexOf("/");
        int indexAdd = eq.indexOf("+");
        int indexSub = eq.indexOf("-");
        if (indexPow != -1) {
            return indexPow;
        } else if (indexMul != -1 || indexDiv != -1) {
            if (indexMul != -1 && (indexMul < indexDiv || indexDiv == -1)) {
                return indexMul;
            } else if (indexDiv != -1) {
                return indexDiv;
            }
        } else if (indexAdd != -1 || indexSub != -1) {
            if (indexAdd != -1 && (indexAdd < indexSub || indexSub == -1)) {
                return indexAdd;
            } else if (indexSub != -1) {
                return indexSub;
            }
        }
        return -1;
    }

    //finds the index of the previous mathematical operator from the current operator
    int indexOfPrevOperator(String eq, int from) {
        int lastAdd = eq.lastIndexOf("+", from - 1);
        int lastSub = eq.lastIndexOf("-", from - 1);
        int lastMul = eq.lastIndexOf("*", from - 1);
        int lastDiv = eq.lastIndexOf("/", from - 1);
        int last = Math.max(Math.max(lastAdd, lastSub), Math.max(lastMul, lastDiv));
        if (last != -1) {
            return last;
        } else {
            return 0;
        }
    }

    //finds the index of the next mathematical operator from the current operator
    int indexOfNextOperator(String eq, int from) {
        int nextAdd = eq.indexOf("+", from + 1);
        if (nextAdd == -1) {
            nextAdd = Integer.MAX_VALUE;
        }
        int nextSub = eq.indexOf("-", from + 1);
        if (nextSub == -1) {
            nextSub = Integer.MAX_VALUE;
        }
        int nextMul = eq.indexOf("*", from + 1);
        if (nextMul == -1) {
            nextMul = Integer.MAX_VALUE;
        }
        int nextDiv = eq.indexOf("/", from + 1);
        if (nextDiv == -1) {
            nextDiv = Integer.MAX_VALUE;
        }
        int next = Math.min(Math.min(nextAdd, nextSub), Math.min(nextMul, nextDiv));
        if (next < Integer.MAX_VALUE) {
            return next;
        } else {
            return eq.length();
        }
    }

    //simplify the equation more
    String simplify(String eq, int prev, int first, int next) {
        double prevNum;
        double nextNum;
        double result;
        if (prev == 0) {
            prevNum = Double.parseDouble(eq.substring(prev, first));
        } else {
            prevNum = Double.parseDouble(eq.substring(prev + 1, first));
        }
            //the reason for this if statement is if there is no previous operator, prev is = 0
            //so eq.substring(0, prev + 1) would return the first character of the eq
            //even though it should be blank

        nextNum = Double.parseDouble(eq.substring(first + 1, next));

        if (eq.charAt(first) == '^') {
            result = Math.pow(prevNum, nextNum);
        } else if (eq.charAt(first) == '*') {
            result = (prevNum * nextNum);
        } else if (eq.charAt(first) == '/') {
            result = (prevNum / nextNum);
        } else if (eq.charAt(first) == '+') {
            result = (prevNum + nextNum);
        } else {
            result = (prevNum - nextNum);
        }

        if (prev == 0) {
            //the reason for this is the same reason as detailed above
            return (result + eq.substring(next));
        } else {
            return (eq.substring(0, prev + 1) + result + eq.substring(next));
        }
    }
}
