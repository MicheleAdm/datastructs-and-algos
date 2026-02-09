public class SelectionSort {

    public static void main(String... args) {

        int[] arr = new int[] {5,1,8,7,5,3,5,6,9,0,2,1,6,-1,0, Integer.MAX_VALUE, Integer.MIN_VALUE, 907};

        printArr(arr);

        int minIndex;
        int i = 0;

        while (i<arr.length) {
            int minVal = arr[i];
            minIndex = i;
            for(int j = i+1; j<arr.length; j++) {
                if(arr[j] < minVal) {
                    minVal = arr[j];
                    minIndex = j;
                }
            }
            int tmp = arr[i];
            arr[i] = minVal;
            arr[minIndex] = tmp;
            i++;
        }

        System.out.println("\n");
        printArr(arr);
    }

    private static void printArr(int[] arr) {
        for(int i : arr) {
            System.out.print(i + " ");
        }
    }
}
