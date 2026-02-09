public class QuickSort {

    public static void main(String... args) {
        int[] arr = new int[] {6,1,7,5,123,7,3,9,0,3,1,6,23,7,88,6,8,0,7,6};
        printArr(arr);
        quickSort(arr, 0, arr.length-1);
        System.out.print("\n");
        printArr(arr);
    }

    public static void quickSort(int[] arr, int start, int end) {
        if(end <= start) return;
        int pivotIndex = partition(arr, start, end);
        quickSort(arr, start, pivotIndex-1);
        quickSort(arr, pivotIndex+1, end);
    }

    private static void printArr(int[] arr) {
        for(int i : arr) {
            System.out.print(i+" ");
        }
    }

    private static int partition(int[] arr, int start, int end) {
        int pivot = arr[end];

        int i = start-1;

        for(int j = start; j<end; j++) {
            int jVal = arr[j];
            if(jVal < pivot) {
                i++;
                int tmp = arr[i];
                arr[i] = jVal;
                arr[j] = tmp;
            }
        }
        i++;
        int tmp = arr[i];
        arr[i] = arr[end];
        arr[end] = tmp;
        return i;
    }
}
