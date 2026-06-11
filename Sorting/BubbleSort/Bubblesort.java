package Sorting.BubbleSort;

// /bubble sort :  1. Compare two adjacenet ele and swap them if it in wrong positon

//                 2.  For every  pass, the largest element move  to end and 1 elemet get sorted.

class BubbleSort {

    public static void Display(int[] arr) {

        for (int x : arr) {

            System.out.print(x + " ");
        }
    }

    public static void bubblesort(int[] arr) {

        int n = arr.length;

        for (int i = 0; i < n; i++) {
            boolean isSwap = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    isSwap = true;

                }
            }
            if (!isSwap) {
                return;
            }
        }

    }

    public static void main(String[] args) {
        int[] arr = { 1, 34, 432, 4, 5, 2, 7, 5 };
        bubblesort(arr);
        Display(arr);

    }
}