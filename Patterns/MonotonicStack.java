/*
The task of this code is fill an array with next greater elements
It uses time complexity of (2N)
Space complexity is O(N) + O(N) as a stack is used as well as an answer array.
*/

import java.util.Stack;

public class Monotonic {
    public static void main(String[] args) {
        int arr[] = {4, 12, 5, 3, 1, 2, 5, 3, 1, 2, 4, 6};
        int answer[] = new int[arr.length];
        Stack<Integer> stack = new Stack<>();
        for(int i=arr.length-1; i>=0; i--) {
            while(!stack.isEmpty() && stack.peek() <= arr[i]) stack.pop();

            if(stack.isEmpty()) answer[i] = -1;
            else answer[i] = stack.peek();

            stack.push(arr[i]);
        }

        for(int val : answer) System.err.print(val + " ");
        System.out.println();
    }    
}
