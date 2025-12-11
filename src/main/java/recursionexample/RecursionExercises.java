package recursionexample;

/**
 * Assignment: Recursion mini-tasks.
 *
 * Implement the methods below following the assignment handout.
 * You may add private helper methods if you like.
 */
public class RecursionExercises {

    // Task 1: recursive factorial
    public static long factorialRecursive(int n) {
        // TODO: implement Task 1
        //exception case
        if(n < 0){
            throw new IllegalArgumentException("n must be greater than 0");
        }
        //base case
        if(n == 0 || n == 1){
            return 1;
        }
        //recursive case
            return n*factorialRecursive(n-1);
    }//end of task 1

    // Task 2: iterative factorial
    public static long factorialIterative(int n) {
        // TODO: implement Task 2
        //copy-pasted the above with some tweaks
        if(n < 0){
            throw new IllegalArgumentException("n must be greater than 0");
        }
        //base case
        if(n == 0 || n == 1){
            return 1;
        }
        //iterative case
        long result = 1;
        for(int i = 0; i < n; i++){
            result = result*(i+1);
        }
        return result;
    }//end of task 2

    // Task 3: recursive Fibonacci
    public static long fibonacciRecursive(int n) {
        // TODO: implement Task 3
        //exception case
        if(n < 0){
            throw new IllegalArgumentException("n must be greater than 0");
        }
        //base case
        if(n == 0) {
            return 0;
        }
        if(n == 1){
            return 1;
        }
        //fibonacci case
        return fibonacciRecursive(n-1) + fibonacciRecursive(n-2);
    }//end of task 3

    // Task 4: recursive sum of an array (use the helper below)
    public static long sumArray(int[] data) {
        // TODO: implement Task 4
        //Exception case
        if(data == null){
            throw new IllegalArgumentException("data must not be null");
        }
        //base case
        if(data.length == 0){
            return 0;
        }
        //recursive sum of array
        return sumArrayFromIndex(data, 0);
    }//end of task 4

    // Helper for Task 4
    private static long sumArrayFromIndex(int[] data, int index) {
        // TODO: implement Task 4 helper
        // base cases
        if(index == data.length){
            return 0;
        }
        //recursive helper
        return data[index] + sumArrayFromIndex(data, index+1);
    }//end of task 4 helper

    // Task 5: recursive string reverse
    public static String reverse(String s) {
        // TODO: implement Task 5
        // Exception case
        if(s == null){
            return null;
        }
        //base case
        if(s.length() <= 1){
            return s;
        }
        //recursive array part
        String reversed = reverse(s.substring(1));
        return reversed+s.charAt(0);

        //for personal reference

        //for(int i = s.length()-1; i >=0; i--){
        //     reversed += s.charAt(i);
        //}
    }//end of task 5
}
