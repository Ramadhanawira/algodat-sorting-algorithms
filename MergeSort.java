import java.util.Arrays;

public class MergeSort {
    static void sort(int[] a, int lo, int hi) {
        if (lo >= hi) return;
        int mid = (lo + hi) / 2;
        sort(a, lo, mid);
        sort(a, mid + 1, hi);
        int[] t = new int[hi - lo + 1];
        int i = lo, j = mid + 1, k = 0;
        while (i <= mid && j <= hi) t[k++] = a[i] <= a[j] ? a[i++] : a[j++];
        while (i <= mid) t[k++] = a[i++];
        while (j <= hi) t[k++] = a[j++];
        System.arraycopy(t, 0, a, lo, t.length);
    }

    public static void main(String[] args) {
        int[] a = {64, 25, 12, 22, 11, 90, 5};
        sort(a, 0, a.length - 1);
        System.out.println("Merge Sort: " + Arrays.toString(a));
    }
}