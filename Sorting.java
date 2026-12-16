import java.util.Arrays;

public class Sorting {

    // Menukar isi dua posisi dalam array
    static void swap(int[] a, int i, int j) {
        int t = a[i]; a[i] = a[j]; a[j] = t;
    }

    // 1. BUBBLE SORT
    static void bubble(int[] a) {
        for (int i = 0; i < a.length - 1; i++)
            for (int j = 0; j < a.length - 1 - i; j++)
                if (a[j] > a[j + 1]) swap(a, j, j + 1);
    }

    // 2. QUICK SORT
    static void quick(int[] a, int lo, int hi) {
        if (lo >= hi) return;               // basis: 0 atau 1 elemen sudah urut
        int pivot = a[hi], i = lo;
        for (int j = lo; j < hi; j++)
            if (a[j] < pivot) swap(a, i++, j);
        swap(a, i, hi);                     // pivot masuk ke posisi yang benar
        quick(a, lo, i - 1);                // urutkan bagian kiri pivot
        quick(a, i + 1, hi);                // urutkan bagian kanan pivot
    }

    // 3. SELECTION SORT
    static void selection(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < a.length; j++)
                if (a[j] < a[min]) min = j;
            swap(a, i, min);
        }
    }

    // 4. INSERTION SORT
    static void insertion(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int key = a[i], j = i - 1;
            while (j >= 0 && a[j] > key) a[j + 1] = a[j--];  // geser elemen yang lebih besar
            a[j + 1] = key;                                  // sisipkan key
        }
    }

    // 5. SHELL SORT
    static void shell(int[] a) {
        for (int gap = a.length / 2; gap > 0; gap /= 2)
            for (int i = gap; i < a.length; i++) {
                int key = a[i], j = i;
                while (j >= gap && a[j - gap] > key) { a[j] = a[j - gap]; j -= gap; }
                a[j] = key;
            }
    }

    // 6. MERGE SORT
    static void merge(int[] a, int lo, int hi) {
        if (lo >= hi) return;
        int mid = (lo + hi) / 2;
        merge(a, lo, mid);                  // urutkan setengah kiri
        merge(a, mid + 1, hi);              // urutkan setengah kanan
        int[] tmp = new int[hi - lo + 1];   // gabungkan kedua bagian ke array sementara
        int i = lo, j = mid + 1, k = 0;
        while (i <= mid && j <= hi) tmp[k++] = a[i] <= a[j] ? a[i++] : a[j++];
        while (i <= mid) tmp[k++] = a[i++];
        while (j <= hi) tmp[k++] = a[j++];
        System.arraycopy(tmp, 0, a, lo, tmp.length);  // salin balik ke array asli
    }

    public static void main(String[] args) {
        int[] data = {64, 25, 12, 22, 11, 90, 5};
        System.out.println("Data awal : " + Arrays.toString(data));

        int[] a;
        a = data.clone(); bubble(a);                  System.out.println("Bubble    : " + Arrays.toString(a));
        a = data.clone(); quick(a, 0, a.length - 1);  System.out.println("Quick     : " + Arrays.toString(a));
        a = data.clone(); selection(a);               System.out.println("Selection : " + Arrays.toString(a));
        a = data.clone(); insertion(a);               System.out.println("Insertion : " + Arrays.toString(a));
        a = data.clone(); shell(a);                   System.out.println("Shell     : " + Arrays.toString(a));
        a = data.clone(); merge(a, 0, a.length - 1);  System.out.println("Merge     : " + Arrays.toString(a));
    }
}