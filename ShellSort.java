import java.util.Arrays;

public class ShellSort {
    static void sort(int[] a) {
        for (int g = a.length / 2; g > 0; g /= 2)
            for (int i = g; i < a.length; i++) {
                int k = a[i], j = i;
                while (j >= g && a[j - g] > k) { a[j] = a[j - g]; j -= g; }
                a[j] = k;
            }
    }

    public static void main(String[] args) {
        int[] a = {64, 25, 12, 22, 11, 90, 5};
        sort(a);
        System.out.println("Shell Sort: " + Arrays.toString(a));
    }
}