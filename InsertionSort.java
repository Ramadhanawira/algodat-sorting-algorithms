import java.util.Arrays;

public class InsertionSort {
    static void sort(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int k = a[i], j = i - 1;
            while (j >= 0 && a[j] > k) a[j + 1] = a[j--];
            a[j + 1] = k;
        }
    }

    public static void main(String[] args) {
        int[] a = {64, 25, 12, 22, 11, 90, 5};
        sort(a);
        System.out.println("Insertion Sort: " + Arrays.toString(a));
    }
}