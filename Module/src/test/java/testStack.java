public class testStack {
    public static void main(String[] args) {

        Array_list stack = new Array_list(new String[0]);


        System.out.println(stack.is_empty(stack));
        System.out.println(stack.size(stack));
        stack.push("A");
        stack.push("B");
        stack.push("C");

        System.out.println(stack.size(stack));
        System.out.println(stack.Peek(stack));
        System.out.println(stack.is_empty(stack));


        System.out.println(stack.pop(stack));
        System.out.println(stack.size(stack));
        System.out.println(stack.Peek(stack));


        stack.push("D");
        System.out.println(stack.Peek(stack));
        System.out.println(stack.pop(stack));
        System.out.println(stack.pop(stack));

        System.out.println(stack.is_empty(stack));
        System.out.println(stack.size(stack));
        stack.push("X");
        stack = stack.empty_stack(stack.array);

        System.out.println(stack.is_empty(stack));
        System.out.println(stack.size(stack));

        System.out.println("LLSTACK");
//linked list stack
        Stack_list stack1 = Stack_list.empty_Stack();

        System.out.println(stack1.is_empty(stack1.list)); // true

        stack1.push("A");
        stack1.push("B");
        stack1.push("C");

        System.out.println(stack1.size(stack1.list));
        System.out.println(stack1.peek(stack1.list));
        System.out.println(stack1.pop());
        System.out.println(stack1.pop());
        System.out.println(stack1.size(stack1.list));
        System.out.println(stack1.is_empty(stack1.list));
        System.out.println(stack1.pop());
        System.out.println(stack1.is_empty(stack1.list));
    }
}
