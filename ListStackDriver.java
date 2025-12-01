// ListStackDriver.java
// Completed version implementing S1–S9 stack scenarios.
// DO NOT change the class name or the signature of main().

public class ListStackDriver {

    public static void main(String[] args) {
        // Uncomment ONE of the following lines at a time to run that scenario.

        //runS1_BrowserBackButton();
        //runS2_TextEditorUndo();
        //runS3_BalancedParentheses();
        //runS4_ReverseWord();
        //runS5_DirectoryNavigation();
        //runS6_CalculatorHistory();
        //runS7_PalindromeChecker();
        //runS8_FunctionCallStack();
        //runS9_StackOfPlates();
    }

    // Helper to print a stack from bottom to top without changing it.
    private static <E> void printStack(ListStack<E> stack) {
        ListStack<E> temp = new ListStack<>();
        // Move all items to temp so that the bottom of the original stack
        // ends up at the top of temp.
        while (!stack.isEmpty()) {
            temp.push(stack.pop());
        }

        // Now print from temp (top to bottom) and restore into original.
        System.out.print("[bottom] ");
        ListStack<E> restore = new ListStack<>();
        while (!temp.isEmpty()) {
            E item = temp.pop();
            System.out.print(item);
            if (!temp.isEmpty()) {
                System.out.print(" | ");
            }
            restore.push(item);
        }
        System.out.println(" [top]");
        // Restore items back to the original stack.
        while (!restore.isEmpty()) {
            stack.push(restore.pop());
        }
    }

    // S1 – Browser Back Button
    private static void runS1_BrowserBackButton() {
        System.out.println("=== S1 – Browser Back Button ===");

        ListStack<String> history = new ListStack<>();

        // Visiting pages
        visitPage(history, "google.com");
        visitPage(history, "school.edu");
        visitPage(history, "news.com");
        visitPage(history, "maps.com");

        // Pressing Back a few times
        goBack(history);
        goBack(history);
        goBack(history);
    }

    private static void visitPage(ListStack<String> history, String url) {
        history.push(url);
        System.out.println("Visited: " + url);
        System.out.println("Current page: " + history.peek());
        System.out.print("History: ");
        printStack(history);
        System.out.println();
    }

    private static void goBack(ListStack<String> history) {
        if (history.size() <= 1) {
            System.out.println("No more pages to go back to.");
            return;
        }
        String last = history.pop();
        System.out.println("Back from: " + last);
        System.out.println("Now on: " + history.peek());
        System.out.print("History: ");
        printStack(history);
        System.out.println();
    }

    // S2 – Undo in a Text Editor
    private static void runS2_TextEditorUndo() {
        System.out.println("=== S2 – Text Editor Undo ===");

        ListStack<String> undoStack = new ListStack<>();
        String text = "";

        // Start with an empty document
        undoStack.push(text);

        text = text + "Hello";
        undoStack.push(text);
        System.out.println("After typing 'Hello': " + text);

        text = text + " world";
        undoStack.push(text);
        System.out.println("After typing ' world': " + text);

        text = text + "!!!";
        undoStack.push(text);
        System.out.println("After typing '!!!': " + text);

        // Undo the last two changes
        System.out.println("\nUndoing last change...");
        undoStack.pop(); // discard current
        text = undoStack.peek();
        System.out.println("Text after undo: " + text);

        System.out.println("Undoing once more...");
        undoStack.pop();
        text = undoStack.peek();
        System.out.println("Text after second undo: " + text);
    }

    // S3 – Checking Balanced Parentheses
    private static void runS3_BalancedParentheses() {
        System.out.println("=== S3 – Checking Balanced Parentheses ===");

        String[] tests = {
                "(a + b)",
                "((a + b) * c)",
                "(a + b))(",
                "(())",
                "((())"
        };

        for (String expr : tests) {
            boolean balanced = isBalanced(expr);
            System.out.println(expr + " -> " + (balanced ? "balanced" : "NOT balanced"));
        }
    }

    private static boolean isBalanced(String expr) {
        ListStack<Character> stack = new ListStack<>();
        for (int i = 0; i < expr.length(); i++) {
            char ch = expr.charAt(i);
            if (ch == '(') {
                stack.push(ch);
            } else if (ch == ')') {
                if (stack.isEmpty()) {
                    return false;
                }
                stack.pop();
            }
        }
        return stack.isEmpty();
    }

    // S4 – Reversing a Word
    private static void runS4_ReverseWord() {
        System.out.println("=== S4 – Reversing a Word ===");

        String word = "datastructures";
        ListStack<Character> stack = new ListStack<>();

        for (int i = 0; i < word.length(); i++) {
            stack.push(word.charAt(i));
        }

        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }

        System.out.println("Original word: " + word);
        System.out.println("Reversed word: " + reversed.toString());
    }

    // S5 – Directory Navigation
    private static void runS5_DirectoryNavigation() {
        System.out.println("=== S5 – Directory Navigation ===");

        ListStack<String> path = new ListStack<>();

        cd(path, "home");
        cd(path, "user");
        cd(path, "documents");
        cd(path, "cs205");

        cdUp(path);
        cd(path, "photos");
        cdUp(path);
        cdUp(path);
    }

    private static void cd(ListStack<String> path, String folder) {
        path.push(folder);
        System.out.print("cd " + folder + " -> path now: /");
        printStack(path);
    }

    private static void cdUp(ListStack<String> path) {
        if (path.isEmpty()) {
            System.out.println("Already at root; cannot go up.");
        } else {
            String removed = path.pop();
            System.out.print("cd .. (leaving " + removed + ") -> path now: /");
            printStack(path);
        }
    }

    // S6 – Calculator History
    private static void runS6_CalculatorHistory() {
        System.out.println("=== S6 – Calculator History ===");

        ListStack<String> history = new ListStack<>();

        pushOp(history, "5 + 3 = 8");
        pushOp(history, "8 * 2 = 16");
        pushOp(history, "16 - 4 = 12");

        undoOp(history);
        undoOp(history);
    }

    private static void pushOp(ListStack<String> history, String op) {
        history.push(op);
        System.out.println("Performed: " + op);
        System.out.print("History: ");
        printStack(history);
        System.out.println();
    }

    private static void undoOp(ListStack<String> history) {
        if (history.isEmpty()) {
            System.out.println("No operations to undo.");
            return;
        }
        String undone = history.pop();
        System.out.println("Undo: " + undone);
        System.out.print("History now: ");
        printStack(history);
        System.out.println();
    }

    // S7 – Palindrome Checker
    private static void runS7_PalindromeChecker() {
        System.out.println("=== S7 – Palindrome Checker ===");

        String[] tests = {"racecar", "level", "hello", "abba", "abc"};

        for (String word : tests) {
            boolean isPal = isPalindrome(word);
            System.out.println(word + " -> " + (isPal ? "palindrome" : "not palindrome"));
        }
    }

    private static boolean isPalindrome(String word) {
        ListStack<Character> stack = new ListStack<>();
        for (int i = 0; i < word.length(); i++) {
            stack.push(word.charAt(i));
        }
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }
        return word.equals(reversed.toString());
    }

    // S8 – Function Call Stack Simulator
    private static void runS8_FunctionCallStack() {
        System.out.println("=== S8 – Function Call Stack Simulator ===");

        ListStack<String> calls = new ListStack<>();

        call(calls, "main");
        call(calls, "readData");
        call(calls, "processData");
        returnFrom(calls); // return from processData
        call(calls, "saveResults");
        returnFrom(calls); // return from saveResults
        returnFrom(calls); // return from readData
        returnFrom(calls); // return from main
    }

    private static void call(ListStack<String> calls, String functionName) {
        calls.push(functionName);
        System.out.print("Call " + functionName + " -> call stack: ");
        printStack(calls);
    }

    private static void returnFrom(ListStack<String> calls) {
        if (calls.isEmpty()) {
            System.out.println("No function to return from.");
            return;
        }
        String fn = calls.pop();
        System.out.print("Return from " + fn + " -> call stack: ");
        printStack(calls);
    }

    // S9 – Stack of Plates (Capacity-Limited Stack)
    private static void runS9_StackOfPlates() {
        System.out.println("=== S9 – Stack of Plates (Capacity-Limited Stack) ===");

        int capacity = 3;
        ListStack<String> plates = new ListStack<>();

        pushPlate(plates, capacity, "Plate 1");
        pushPlate(plates, capacity, "Plate 2");
        pushPlate(plates, capacity, "Plate 3");
        pushPlate(plates, capacity, "Plate 4"); // should be rejected

        System.out.println("\nTaking plates off the stack...");
        while (!plates.isEmpty()) {
            String p = plates.pop();
            System.out.println("Took: " + p);
        }
    }

    private static void pushPlate(ListStack<String> plates, int capacity, String plate) {
        if (plates.size() == capacity) {
            System.out.println("Cannot push '" + plate + "' – stack is at capacity (" + capacity + ")");
            return;
        }
        plates.push(plate);
        System.out.print("Pushed '" + plate + "' -> stack: ");
        printStack(plates);
    }
}
