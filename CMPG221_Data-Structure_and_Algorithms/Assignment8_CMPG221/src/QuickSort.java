import java.sql.SQLOutput;
import java.util.Scanner;

public class QuickSort {
    public static void quickSort(int[] list) {
        quickSort(list, 0, list.length - 1);
    }

    private static void quickSort(int[] list, int first, int last) {
        if (last > first) {
            int pivotIndex = partition(list, first, last);
            quickSort(list, first, pivotIndex - 1);
            quickSort(list, pivotIndex + 1, last);
        }
    }

    /** Partition the array list[first..last] */
    private static int partition(int[] list, int first, int last) {
        int pivot = list[first]; // Choose the first element as the pivot
        int low = first + 1; // Index for forward search
        int high = last; // Index for backward search

        while (high > low) {
            // Search forward from left
            while (low <= high && list[low] <= pivot)
                low++;

            // Search backward from right
            while (low <= high && list[high] > pivot)
                high--;

            // Swap two elements in the list
            if (high > low) {
                int temp = list[high];
                list[high] = list[low];
                list[low] = temp;
            }
        }

        while (high > first && list[high] >= pivot)
            high--;

        // Swap pivot with list[high]
        if (pivot > list[high]) {
            list[first] = list[high];
            list[high] = pivot;
            return high;
        }
        else {
            return first;
        }
    }

    /** A test method */
    public static void main(String[] args) {
        System.out.println("The quick sort method is one of the methods used to sort elements in an array.");
        System.out.println();
        System.out.println("It consists of three parts to consider while sorting the array");
        System.out.println();
        System.out.println("We have Pivot, High and low");
        System.out.println();
        int[] list = {31, 14, 70, 12, 92, 46, 45, 89, 42, 40, 60, 24, 39, 46, 43, 92};
        System.out.println("First print out our unsorted array");
        for (int i = 0; i < list.length; i++)
            System.out.print(list[i] + " ");
        System.out.println();
        int pivot = list[0];
        System.out.println("Then we have to select our pivot which is ");
        System.out.println();

        int low = list[1];

        int high = list[list.length - 1];


        System.out.println("After we find the high and low together: our high is " + high + " And the low is " + low );
        System.out.println();

        System.out.println("The list is divided to sublist to be sorted and then return a sorted array");

        quickSort(list);
        for (int i = 0; i < list.length; i++)
            System.out.print(list[i] + " ");

    }
}