import java.util.Arrays;

public class IntrospectiveSort {
    private static final int INSERTION_SORT_THRESHOLD = 16;

    public static void introSort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        int maxDepth = 2 * (int) (Math.log(arr.length) / Math.log(2));
        introSortUtil(arr, 0, arr.length - 1, maxDepth);
    }

    private static void introSortUtil(int[] arr, int left, int right, int maxDepth) {
        int size = right - left + 1;

        if (size <= 1) {
            return;
        }

        if (size <= INSERTION_SORT_THRESHOLD) {
            insertionSort(arr, left, right);
            return;
        }

        if (maxDepth == 0) {
            heapSort(arr, left, right);
            return;
        }

        int pivot = partition(arr, left, right);
        introSortUtil(arr, left, pivot - 1, maxDepth - 1);
        introSortUtil(arr, pivot + 1, right, maxDepth - 1);
    }

    private static void insertionSort(int[] arr, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= left && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
    }

    private static int partition(int[] arr, int left, int right) {
        int mid = left + (right - left) / 2;
        int pivot = arr[mid];
        swap(arr, mid, right);

        int storeIndex = left;
        for (int i = left; i < right; i++) {
            if (arr[i] < pivot) {
                swap(arr, storeIndex, i);
                storeIndex++;
            }
        }

        swap(arr, storeIndex, right);
        return storeIndex;
    }

    private static void heapSort(int[] arr, int left, int right) {
        int heapSize = right - left + 1;

        for (int i = heapSize / 2 - 1; i >= 0; i--) {
            heapify(arr, left, heapSize, i);
        }

        for (int i = heapSize - 1; i > 0; i--) {
            swap(arr, left, left + i);
            heapify(arr, left, i, 0);
        }
    }

    private static void heapify(int[] arr, int start, int heapSize, int root) {
        int largest = root;
        int left = 2 * root + 1;
        int right = 2 * root + 2;

        if (left < heapSize && arr[start + left] > arr[start + largest]) {
            largest = left;
        }

        if (right < heapSize && arr[start + right] > arr[start + largest]) {
            largest = right;
        }

        if (largest != root) {
            swap(arr, start + root, start + largest);
            heapify(arr, start, heapSize, largest);
        }
    }

    private static void swap(int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {29, 10, 14, 37, 13, 4, 9, 41, 2, 25};

        System.out.println("Array before sorting: " + Arrays.toString(arr));
        introSort(arr);
        System.out.println("Array after sorting: " + Arrays.toString(arr));
    }
}
