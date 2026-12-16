import java.util.Arrays;

public class QuickSort {
    static void sort(int[] a, int lo, int hi) {
        if (lo >= hi) return;
        int p = a[hi], i = lo;
        for (int j = lo; j < hi; j++)
            if (a[j] < p) { int t = a[i]; a[i++] = a[j]; a[j] = t; }
        int t = a[i]; a[i] = a[hi]; a[hi] = t;
        sort(a, lo, i - 1);
        sort(a, i + 1, hi);
    }

    public static void main(String[] args) {
        int[] a = {64, 25, 12, 22, 11, 90, 5};
        sort(a, 0, a.length - 1);
        System.out.println("Quick Sort: " + Arrays.toString(a));
    }
}