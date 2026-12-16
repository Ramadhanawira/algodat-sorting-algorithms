import java.util.Arrays;

public class BubbleSort {
    static void sort(int[] a) {
        for (int i = 0; i < a.length - 1; i++)
            for (int j = 0; j < a.length - 1 - i; j++)
                if (a[j] > a[j + 1]) { int t = a[j]; a[j] = a[j + 1]; a[j + 1] = t; }
    }

    public static void main(String[] args) {
        int[] a = {64, 25, 12, 22, 11, 90, 5};
        sort(a);
        System.out.println("Bubble Sort: " + Arrays.toString(a));
    }
}