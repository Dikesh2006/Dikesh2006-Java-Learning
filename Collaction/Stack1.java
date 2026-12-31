import java.util.Stack;

class main {
    public static void main(String[] args) {

        // Create Stack
        Stack<Integer> stack = new Stack<>();

        // 1. Push Operation (Insert Elements)
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        

        System.out.println("Stack: " + stack);

        // 2. Peek Operation (Get Top Element)
        System.out.println("Top Element: " + stack.peek());

        // 3. Pop Operation (Remove Top Element)
        System.out.println("Removed Element: " + stack.pop());

        System.out.println("After Pop: " + stack);

        // 4. Search Operation
        System.out.println("Position of 10: " + stack.search(10));

        // 5. Empty Operation
        System.out.println("Is Stack Empty? " + stack.empty());

        // 6. Size Operation
        System.out.println("Stack Size: " + stack.size());
    }
}