package in.blr.cdac.pgdac.day7;

import java.util.Stack;

public class StackInJavaUtils {
	public static void main(String[] args) {
		Stack<String> stack = new Stack<String>();
		stack.push("push1");
		stack.push("push2");
		System.out.println(stack.peek());
		stack.pop();
		System.out.println(stack.peek());
		stack.pop();
		System.out.println(stack.peek()); // EmptyStackException
		stack.pop();
	}
}
