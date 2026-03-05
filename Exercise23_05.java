/**
 * Name: Merge Sort Example
 * Purpose: This program demonstrates the merge sort algorithm by sorting several arrays of integers.
 * Programmer: Alex Kurcan
 * Date: 03/05/2026
 */


/**
 * Simple Merge Sort Example
 * 
 * This program sorts an array of numbers using the merge sort algorithm.
 * The code is kept simple and the comments explain what’s happening in plain English.
 */
public class Exercise23_05 {

    // Public method to sort an array
    public static void mergeSort(int[] arr) {
        mergeSort(arr, 0, arr.length - 1);
    }

    // Private helper: sorts part of the array from start to end
    private static void mergeSort(int[] arr, int start, int end) {
        if (start < end) {
            int mid = (start + end) / 2;

            // Sort left half
            mergeSort(arr, start, mid);
            // Sort right half
            mergeSort(arr, mid + 1, end);

            // Merge the two halves together
            merge(arr, start, mid, end);
        }
    }

    // Merge two sorted halves of the array
    private static void merge(int[] arr, int start, int mid, int end) {
        int[] temp = new int[end - start + 1];
        int left = start;    // pointer for left side
        int right = mid + 1; // pointer for right side
        int index = 0;       // pointer for temp array

        // Pick the smaller number from left or right side
        while (left <= mid && right <= end) {
            if (arr[left] <= arr[right]) {
                temp[index++] = arr[left++];
            } else {
                temp[index++] = arr[right++];
            }
        }

        // Copy leftover numbers from left side (if any)
        while (left <= mid) {
            temp[index++] = arr[left++];
        }

        // Copy leftover numbers from right side (if any)
        while (right <= end) {
            temp[index++] = arr[right++];
        }

        // Copy sorted numbers back to original array
        for (int i = 0; i < temp.length; i++) {
            arr[start + i] = temp[i];
        }
    }

    // Helper method to print the array with a label
    private static void printArray(int[] arr, String label) {
        System.out.print(label + ": ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println();
    }

    // Main method to test the merge sort
    public static void main(String[] args) {
        System.out.println("=== Merge Sort Demo ===\n");

        int[] test1 = {2, 3, 2, 5, 6, 1, -2, 3, 14, 12, -5};
        printArray(test1, "Before sorting");
        mergeSort(test1);
        printArray(test1, "After sorting");
        System.out.println();

        int[] test2 = {1, 2, 3, 4, 5, 6, 7};
        printArray(test2, "Before sorting");
        mergeSort(test2);
        printArray(test2, "After sorting");
        System.out.println();

        int[] test3 = {9, 8, 7, 6, 5, 4, 3, 2, 1};
        printArray(test3, "Before sorting");
        mergeSort(test3);
        printArray(test3, "After sorting");
        System.out.println();

        int[] test4 = {42};
        printArray(test4, "Before sorting");
        mergeSort(test4);
        printArray(test4, "After sorting");
        System.out.println();

        System.out.println("=== All tests done! ===");
    }
}