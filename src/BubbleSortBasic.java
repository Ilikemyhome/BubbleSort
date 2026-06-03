public class BubbleSortBasic {
    // Basic bubble sort always preforms n-1 passes
    public static void bubbleSort(int[] arr) {
        int n = arr.length;

        // outer loop controls num of passes
        for(int i = 0; i < n - 1; i++) {

            // inner loop compares adjacent elements
            for(int j = 0; j < n - i - 1; j++) {

                // swap if out of order
                if(arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}

