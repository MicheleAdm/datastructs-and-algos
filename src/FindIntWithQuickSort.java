import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FindIntWithQuickSort {
    public static void main(String ... args) {

        int arr[] = new int[] {2,1,0,-6,-56,87,3,-56,3,-656,3,27,67,67,-56,56,-57,567,35312,12,35,57,6,6353,53,4,58,-7,-3};

        //int arr[] = new int[] {-5,-3,-8,-3,-8,-3,-10};

        PositiveStartingIndex positivesStartingIndex = new PositiveStartingIndex();
        quickSort(arr, 0, arr.length-1, positivesStartingIndex);
        System.out.print("\nFinal Array: ");
        printArr(arr);
        System.out.println("- positivesStartingIndex : " + positivesStartingIndex.i.orElse(-1));

        int minimumPositiveNumOutOfArray = 1;
        if(positivesStartingIndex.i.isPresent()) {
            for (int i = positivesStartingIndex.i.get(); i < arr.length - 1; i++) {
                if (arr[i + 1] > (arr[i] + 1)) {
                    minimumPositiveNumOutOfArray = arr[i] + 1;
                    break;
                }
            }
        }
        System.out.println("minimum positive int out of array: " + minimumPositiveNumOutOfArray);
    }

    private static void printArr(int[] arr) {
        for(int i : arr) {
            System.out.print(i + " ");
        }
    }

    private static void quickSort(int[] arr, int start, int end, PositiveStartingIndex positivesStartingIndex) {
        if(end<=start) return;
        System.out.print("\n");
        System.out.print("start: " + start + ", end: " + end);
        System.out.print("\n");
        printArr(arr);
        System.out.print("\n");
        int pivotIndex = partition(arr, start, end, positivesStartingIndex);
        quickSort(arr, start, pivotIndex-1, positivesStartingIndex);
        quickSort(arr, pivotIndex+1, end, positivesStartingIndex);
    }

    private static int partition(int[] arr, int start, int end, PositiveStartingIndex positivesStartingIndex) {
        int pivotElem = arr[end];

        int i = start-1;
        for(int j = start; j<end; j++) {
            if(arr[j]<pivotElem) {
                int tmp = arr[++i];
                arr[i] = arr[j];
                arr[j] = tmp;
                updatePositiveStartingIndex(positivesStartingIndex, arr[i], i);
            }
            updatePositiveStartingIndex(positivesStartingIndex, arr[j], j);
        }
        int tmp = arr[++i];
        arr[i] = pivotElem;
        arr[end] = tmp;
        updatePositiveStartingIndex(positivesStartingIndex, arr[i], i);
        updatePositiveStartingIndex(positivesStartingIndex, arr[end], end);
        return i;
    }

    private static void updatePositiveStartingIndex(PositiveStartingIndex positivesStartingIndex, int other, int otherIndex) {
        if(other <= 0) {
            return;
        }

        if (positivesStartingIndex.val.isPresent()) {
            if (other <= positivesStartingIndex.val.get()) {
                positivesStartingIndex.val = Optional.of(other);
                positivesStartingIndex.i = Optional.of(otherIndex);
            }
        } else {
            positivesStartingIndex.val = Optional.of(other);
            positivesStartingIndex.i = Optional.of(otherIndex);
        }
    }

    private static class PositiveStartingIndex {
        Optional<Integer> i;
        Optional<Integer> val;

        private PositiveStartingIndex() {
            this.i = Optional.empty();
            this.val = Optional.empty();
        }
    }
}
