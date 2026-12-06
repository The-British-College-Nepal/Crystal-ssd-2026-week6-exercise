
package collections;

import java.util.Stack;

/**
 * A simple number sorter based on the use of two stacks.
 *
 * Your task in Issue #2:
 * Implement sort(int[] numbers, boolean ascending) using two Stack<Integer>
 * instances (srcStack and destStack) and print the sorted numbers prefixed
 * with "Sorted: ".
 *
 * @author mdixon (adapted for SSD 2026 by Sudan Pudasaini)
 */
public class NumberSorter {

    /**
     * Sorts the given array of integers into order, then outputs to the console.
     *
     * @param numbers   the numbers to be sorted and output.
     * @param ascending true for ascending order, false for descending order.
     */
    public void sort(int[] numbers, boolean ascending) {

        Stack<Integer> srcStack = new Stack<>();
        Stack<Integer> destStack = new Stack<>();

        // Step 1: Push all numbers onto srcStack
        for (int number : numbers) {
            srcStack.push(number);
        }

        // Step 2: Sort using the two stacks
        while (!srcStack.isEmpty()) {

            int next = srcStack.pop();

            while (!destStack.isEmpty() &&
                    (ascending ? destStack.peek() > next : destStack.peek() < next)) {

                srcStack.push(destStack.pop());
            }

            destStack.push(next);
        }

        // Step 3: Print the sorted numbers
        System.out.print("Sorted: ");

        while (!destStack.isEmpty()) {
            System.out.print(destStack.pop() + " ");
        }

        System.out.println();
    }
}
