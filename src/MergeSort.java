public class MergeSort {

    public static void main(String... args) {
        int[] arr = new int[]{1,9,3,5,6,7,4,8,2,-1,0,1,1,-123219328,223423, -5656, 10101010};
        printArr(arr);
        mergeSort(arr);
        System.out.println("\n");
        printArr(arr);
    }

    private static void mergeSort(int[] arr) {
        if(arr.length <= 1) {
            return;
        }

        int middle = arr.length / 2;

        int[] leftArray = new int[middle];
        int[] rightArray = new int[arr.length - middle];

        int j = 0;
        for(int i = 0; i<arr.length; i++) {
            if(i<middle) {
                leftArray[i] = arr[i];
            } else {
                rightArray[j] = arr[i];
                j++;
            }
        }

        mergeSort(leftArray);
        mergeSort(rightArray);

        merge(leftArray, rightArray, arr);
    }

    private static void merge(int[] leftArr, int[] rightArr, int[] arr) {

        int i = 0, l = 0, r = 0;

        while (l < leftArr.length && r < rightArr.length) {
            if(leftArr[l] < rightArr[r]) {
                arr[i] = leftArr[l];
                l++;
                i++;
            } else {
                arr[i] = rightArr[r];
                r++;
                i++;
            }
        }

        while (l < leftArr.length) {
            arr[i] = leftArr[l];
            l++;
            i++;
        }

        while (r < rightArr.length) {
            arr[i] = rightArr[r];
            r++;
            i++;
        }
    }

    private static void printArr(int[] arr) {
        for(int i : arr) {
            System.out.print(i+" ");
        }
    }

}
