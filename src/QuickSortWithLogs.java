public class QuickSortWithLogs {
    public static void main(String ... args) {

        int arr[] = new int[] {-6,-56,87,3,-56,3,-656,2,3,27,67,67,-56,56,-57,567,35312,12,35,57,6,6353,53,4,58,-7,-3};

        quickSort(arr, 0, arr.length-1);
        System.out.print("\nFinal Array: ");
        printArr(arr);
    }

    private static void printArr(int[] arr) {
        for(int i : arr) {
            System.out.print(i + " ");
        }
    }

    private static void quickSort(int[] arr, int start, int end) {
        if(end<=start) return;
        System.out.print("\n");
        System.out.print("start: " + start + ", end: " + end);
        System.out.print("\n");
        printArr(arr);
        System.out.print("\n");
        int pivotIndex = partition(arr, start, end);
        quickSort(arr, start, pivotIndex-1);
        quickSort(arr, pivotIndex+1, end);
    }

    private static int partition(int[] arr, int start, int end) {
        int pivotElem = arr[end];

        int i = start-1;
        for(int j = start; j<end; j++) {
            if(arr[j]<pivotElem) {
                int tmp = arr[++i];
                arr[i] = arr[j];
                arr[j] = tmp;
            }
        }
        int tmp = arr[++i];
        arr[i] = pivotElem;
        arr[end] = tmp;
        return i;
    }
}
