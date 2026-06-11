
// Selectionsort:
// -> divides the array into 2 half->1. sorted 2. Unsorted
// -> Pick the smallest element from the unsorted part and swap with the 1 st element from the unsorted part

class Selectionsort {

    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            int minIndex = i;
            for (int j = i; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }

            }

            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }

    public static void main(String[] args) {
        int[] arr = { 2, 4, 5, 2, 5, 1, 543, 23, 43, 53 };
        selectionSort(arr);

        for (int x : arr) {
            System.out.print(x + " ");
        }

    }
}