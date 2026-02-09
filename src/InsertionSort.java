public class InsertionSort {

    public static void main(String... args) {
        int arr[] = new int[]{1,7,5,2,6,9,0,-1,6,8,-6256, 787687,-2};
        printArr(arr);

        for(int i = 1; i<arr.length; i++) {
            int tmp = arr[i];
            int j = i-1;

            while (j>=0 && arr[j] > tmp) {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = tmp;

            /*for(int j = i-1; j>=0; j--) {
                if(arr[j]>tmp) {
                    arr[j+1] = arr[j];
                    if(j==0) {
                        arr[j] = tmp;
                    }
                } else {
                    arr[j+1] = tmp;
                    break;
                }
            }*/
        }

        printArr(arr);
    }

    private static void printArr(int[] arr) {
        for(int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println("\n");
    }
}
