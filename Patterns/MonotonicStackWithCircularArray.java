/*
The simple monotonic stack code looks to the right if a greater element exists.
This code assumes the input array as circular array by using a trick i.e doubly duplicating the array to make the elements to the left also available.
This enssures that the next greater element is found in the entire array, not just to the right.
The time complexity of this algo is O(4N) with space complexity as O(N) # for the answer array  + O(2N) # For the stack.
*/

import java.util.Stack;

public class MonotonicStack {
    public static void main(String[] args) {
        int arr[] = {4, 12, 5, 3, 1, 2, 5, 3, 1, 2, 4, 6};
        int n = arr.length;
        int answer[] = new int[n];
        Stack<Integer> stack = new Stack<>();
        for(int i=2*n-1; i>=0; i--) {
            while(!stack.isEmpty() && stack.peek() <= arr[i%n]) stack.pop();

            if(i < n) answer[i] = stack.isEmpty() ? -1 : stack.peek(); 

            stack.push(arr[i%n]);
        }

        for(int val : answer) System.out.print(val + " ");
        System.out.println();
    }
}
