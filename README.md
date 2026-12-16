# Algodat - Sorting Algorithms

## Deskripsi

Repositori ini berisi implementasi enam algoritma pengurutan data (*Sorting Algorithms*) menggunakan bahasa pemrograman Java. Setiap algoritma digunakan untuk mengurutkan sekumpulan bilangan dari nilai terkecil hingga terbesar (*ascending*).

Terdapat enam algoritma yang dibuat dalam file terpisah dan satu program gabungan yang menjalankan seluruh algoritma tersebut. Setiap program menggunakan data awal yang sama agar proses dan hasil pengurutan dapat dipahami serta dibandingkan.

## 1. Bubble Sort (`BubbleSort.java`)

### Pengertian
Bubble Sort merupakan algoritma pengurutan yang bekerja dengan membandingkan dua elemen yang bersebelahan. Apabila elemen di sebelah kiri memiliki nilai lebih besar, kedua elemen akan ditukar.

### Cara Kerja Kode
1. Program mengimpor `Arrays` untuk membantu menampilkan isi array.
2. Method `sort(int[] a)` digunakan untuk melakukan proses pengurutan terhadap array.
3. Perulangan pertama (`for`) mengatur berapa kali proses pengurutan dilakukan.
4. Perulangan kedua membandingkan setiap elemen dengan elemen yang berada tepat di sebelahnya.
5. Kondisi `if (a[j] > a[j + 1])` memeriksa apakah nilai elemen pertama lebih besar dari elemen berikutnya.
6. Jika kondisi terpenuhi, kedua elemen ditukar menggunakan variabel sementara `t`.
7. Proses tersebut dilakukan berulang kali hingga seluruh data berada dalam urutan yang benar.
8. Pada method `main`, program membuat array berisi tujuh angka, memanggil method `sort(a)`, kemudian menampilkan hasil menggunakan `Arrays.toString(a)`.

### Contoh Proses
Data awal:
`[64, 25, 12, 22, 11, 90, 5]`

Pada perbandingan pertama, angka 64 dibandingkan dengan 25. Karena 64 lebih besar, keduanya ditukar. Proses ini berlanjut ke elemen berikutnya hingga angka terbesar bergerak ke posisi paling kanan.

Hasil akhir:
`[5, 11, 12, 22, 25, 64, 90]`

## 2. Insertion Sort (`InsertionSort.java`)

### Pengertian
Insertion Sort merupakan algoritma pengurutan yang bekerja dengan mengambil satu elemen, kemudian memasukkannya ke posisi yang tepat pada bagian data yang sudah terurut.

### Cara Kerja Kode
1. Program mengimpor `Arrays` untuk menampilkan hasil pengurutan.
2. Method `sort(int[] a)` digunakan untuk menjalankan algoritma Insertion Sort.
3. Perulangan `for` dimulai dari indeks 1 karena elemen pertama dianggap sudah terurut.
4. Variabel `k` menyimpan nilai elemen yang akan dimasukkan ke posisi yang tepat.
5. Variabel `j` digunakan untuk memeriksa elemen-elemen sebelumnya.
6. Kondisi `while (j >= 0 && a[j] > k)` memeriksa apakah elemen sebelumnya lebih besar daripada nilai `k`.
7. Jika kondisi terpenuhi, elemen tersebut digeser satu posisi ke kanan.
8. Setelah menemukan posisi yang tepat, nilai `k` dimasukkan menggunakan perintah `a[j + 1] = k`.
9. Proses diulangi hingga seluruh elemen selesai diperiksa.
10. Method `main` menjalankan pengurutan dan menampilkan hasil akhirnya.

### Contoh Proses
Data awal:
`[64, 25, 12, 22, 11, 90, 5]`

Angka 64 dianggap sudah terurut. Selanjutnya, angka 25 diambil dan dibandingkan dengan 64. Karena 25 lebih kecil, angka 64 digeser ke kanan dan 25 ditempatkan di depannya.

Proses yang sama dilakukan terhadap angka berikutnya hingga seluruh data terurut.

Hasil akhir:
`[5, 11, 12, 22, 25, 64, 90]`

## 3. Selection Sort (`SelectionSort.java`)

### Pengertian
Selection Sort merupakan algoritma pengurutan yang bekerja dengan mencari nilai terkecil dari bagian data yang belum terurut, kemudian menempatkannya pada posisi yang sesuai.

### Cara Kerja Kode
1. Program mengimpor `Arrays` untuk menampilkan hasil pengurutan.
2. Method `sort(int[] a)` digunakan untuk menjalankan proses Selection Sort.
3. Perulangan pertama menentukan posisi elemen yang sedang diisi.
4. Variabel `m` digunakan untuk menyimpan indeks elemen terkecil yang ditemukan.
5. Perulangan kedua memeriksa seluruh elemen setelah posisi saat ini.
6. Kondisi `if (a[j] < a[m])` digunakan untuk mencari nilai yang lebih kecil.
7. Jika ditemukan nilai yang lebih kecil, indeks `m` diperbarui.
8. Setelah pencarian selesai, elemen terkecil ditukar dengan elemen pada posisi saat ini menggunakan variabel sementara `t`.
9. Proses diulang hingga seluruh elemen tersusun dengan benar.
10. Method `main` menjalankan proses pengurutan dan menampilkan hasilnya.

### Contoh Proses
Data awal:
`[64, 25, 12, 22, 11, 90, 5]`

Pada proses pertama, program mencari angka terkecil dari seluruh data, yaitu 5. Angka tersebut kemudian ditukar dengan angka 64 yang berada di posisi pertama.

Selanjutnya, pencarian dilakukan pada bagian data yang belum terurut hingga seluruh angka berada pada posisi yang benar.

Hasil akhir:
`[5, 11, 12, 22, 25, 64, 90]`

## 4. Merge Sort (`MergeSort.java`)

### Pengertian
Merge Sort merupakan algoritma pengurutan yang menggunakan metode *Divide and Conquer*, yaitu membagi data menjadi bagian-bagian yang lebih kecil, mengurutkannya, kemudian menggabungkannya kembali.

### Cara Kerja Kode
1. Program mengimpor `Arrays` untuk menampilkan hasil pengurutan.
2. Method `sort(int[] a, int lo, int hi)` digunakan untuk mengurutkan array berdasarkan batas indeks awal (`lo`) dan indeks akhir (`hi`).
3. Kondisi `if (lo >= hi) return` digunakan sebagai kondisi berhenti ketika bagian data hanya memiliki satu elemen atau tidak memiliki elemen.
4. Variabel `mid` digunakan untuk menentukan titik tengah array.
5. Method `sort()` dipanggil kembali untuk mengurutkan bagian kiri dan bagian kanan secara terpisah.
6. Setelah kedua bagian terurut, program membuat array sementara `t` untuk menampung hasil penggabungan.
7. Variabel `i`, `j`, dan `k` digunakan untuk mengatur posisi pembacaan dan penyimpanan elemen.
8. Perulangan `while` membandingkan elemen dari kedua bagian dan memasukkan nilai yang lebih kecil ke dalam array sementara.
9. Jika masih terdapat elemen yang belum dimasukkan dari salah satu bagian, elemen tersebut disalin seluruhnya.
10. Perintah `System.arraycopy()` digunakan untuk menyalin kembali hasil penggabungan ke array asli.
11. Method `main` memanggil `sort(a, 0, a.length - 1)` untuk mengurutkan seluruh elemen, kemudian menampilkan hasilnya.

### Contoh Proses
Data awal:
`[64, 25, 12, 22, 11, 90, 5]`

Data dibagi menjadi dua bagian, kemudian dibagi kembali menjadi bagian yang lebih kecil hingga setiap bagian hanya memiliki satu elemen.

Setelah itu, bagian-bagian tersebut dibandingkan dan digabungkan kembali berdasarkan nilai terkecil hingga menghasilkan susunan yang terurut.

Hasil akhir:
`[5, 11, 12, 22, 25, 64, 90]`

## 5. Quick Sort (`QuickSort.java`)

### Pengertian
Quick Sort merupakan algoritma pengurutan yang menggunakan metode *Divide and Conquer* dengan memilih satu elemen sebagai pivot. Pivot digunakan sebagai acuan untuk membagi data menjadi bagian yang lebih kecil dan lebih besar.

### Cara Kerja Kode
1. Program mengimpor `Arrays` untuk menampilkan hasil pengurutan.
2. Method `sort(int[] a, int lo, int hi)` digunakan untuk mengurutkan data berdasarkan batas indeks awal dan akhir.
3. Kondisi `if (lo >= hi) return` digunakan untuk menghentikan proses rekursi ketika bagian data sudah tidak perlu diurutkan.
4. Variabel `p` menyimpan nilai pivot yang diambil dari elemen terakhir array.
5. Variabel `i` digunakan untuk menentukan posisi elemen yang lebih kecil dari pivot.
6. Perulangan `for` memeriksa setiap elemen dari indeks awal hingga sebelum pivot.
7. Kondisi `if (a[j] < p)` memeriksa apakah nilai elemen lebih kecil dari pivot.
8. Jika kondisi terpenuhi, elemen tersebut ditukar menggunakan variabel sementara `t`.
9. Setelah proses pemeriksaan selesai, pivot ditukar ke posisi yang sesuai.
10. Method `sort()` dipanggil kembali untuk mengurutkan bagian kiri dan kanan pivot.
11. Proses berulang hingga seluruh data tersusun dengan benar.
12. Method `main` menjalankan pengurutan dan menampilkan hasil akhirnya.

### Contoh Proses
Data awal:
`[64, 25, 12, 22, 11, 90, 5]`

Pada proses pertama, angka 5 dipilih sebagai pivot karena merupakan elemen terakhir. Elemen yang lebih kecil dari pivot dipindahkan ke bagian kiri, sedangkan elemen yang lebih besar berada di bagian kanan.

Setelah pivot ditempatkan pada posisinya, proses pengurutan dilanjutkan pada bagian kiri dan kanan hingga seluruh data terurut.

Hasil akhir:
`[5, 11, 12, 22, 25, 64, 90]`

## 6. Shell Sort (`ShellSort.java`)

### Pengertian
Shell Sort merupakan algoritma pengurutan yang merupakan pengembangan dari Insertion Sort. Algoritma ini melakukan perbandingan elemen berdasarkan jarak atau *gap* tertentu, kemudian jarak tersebut dikurangi secara bertahap.

### Cara Kerja Kode
1. Program mengimpor `Arrays` untuk menampilkan hasil pengurutan.
2. Method `sort(int[] a)` digunakan untuk menjalankan proses Shell Sort.
3. Perulangan pertama menentukan nilai *gap* dengan membagi panjang array menjadi dua.
4. Nilai *gap* akan terus dibagi dua hingga mencapai nilai nol.
5. Perulangan kedua memeriksa elemen mulai dari indeks yang sesuai dengan nilai *gap*.
6. Variabel `k` menyimpan nilai elemen yang sedang diproses.
7. Variabel `j` digunakan untuk menentukan posisi elemen yang sedang diperiksa.
8. Kondisi `while (j >= g && a[j - g] > k)` membandingkan elemen saat ini dengan elemen yang memiliki jarak sebesar *gap*.
9. Jika elemen sebelumnya lebih besar, elemen tersebut digeser ke posisi berikutnya.
10. Setelah menemukan posisi yang sesuai, nilai `k` ditempatkan kembali ke dalam array.
11. Proses diulangi dengan nilai *gap* yang semakin kecil hingga seluruh data terurut.
12. Method `main` menjalankan pengurutan dan menampilkan hasilnya.

### Contoh Proses
Data awal:
`[64, 25, 12, 22, 11, 90, 5]`

Dengan tujuh elemen, nilai *gap* awal adalah 3. Program kemudian membandingkan elemen-elemen yang memiliki jarak tiga posisi.

Setelah proses dengan *gap* 3 selesai, jarak diperkecil menjadi 1. Pada tahap ini, program melakukan pengurutan seperti Insertion Sort hingga seluruh data terurut.

Hasil akhir:
`[5, 11, 12, 22, 25, 64, 90]`

## 7. Sorting (`Sorting.java`)

### Pengertian
Sorting.java merupakan program gabungan yang berisi implementasi enam algoritma pengurutan, yaitu Bubble Sort, Quick Sort, Selection Sort, Insertion Sort, Shell Sort, dan Merge Sort dalam satu file Java.

### Cara Kerja Kode
1. Program mengimpor `Arrays` untuk membantu menampilkan data dalam bentuk array.
2. Method `swap(int[] a, int i, int j)` digunakan untuk menukar dua elemen dalam array. Method ini dimanfaatkan oleh beberapa algoritma agar proses pertukaran tidak perlu ditulis berulang kali.
3. Method `bubble()` menjalankan algoritma Bubble Sort dengan membandingkan elemen yang bersebelahan dan menukarnya jika urutannya salah.
4. Method `quick()` menjalankan Quick Sort dengan menentukan pivot, membagi data, kemudian mengurutkan kembali setiap bagian menggunakan rekursi.
5. Method `selection()` menjalankan Selection Sort dengan mencari elemen terkecil dan menukarnya ke posisi yang sesuai.
6. Method `insertion()` menjalankan Insertion Sort dengan mengambil elemen dan menyisipkannya ke posisi yang tepat.
7. Method `shell()` menjalankan Shell Sort dengan menggunakan jarak (*gap*) yang semakin kecil dalam proses pengurutan.
8. Method `merge()` menjalankan Merge Sort dengan membagi array, mengurutkan setiap bagian, kemudian menggabungkannya kembali.
9. Pada method `main`, variabel `data` digunakan untuk menyimpan data awal yang akan diurutkan.
10. Perintah `System.out.println()` pertama menampilkan data awal sebelum dilakukan pengurutan.
11. Variabel `a` digunakan sebagai array sementara untuk menampung salinan data.
12. Perintah `data.clone()` membuat salinan array agar setiap algoritma bekerja menggunakan data awal yang sama tanpa mengubah array asli.
13. Setiap algoritma kemudian dipanggil secara bergantian dan hasilnya langsung ditampilkan menggunakan `Arrays.toString(a)`.
14. Setelah seluruh algoritma selesai dijalankan, program menampilkan hasil pengurutan dari keenam algoritma.

### Contoh Hasil Program

Data awal:
`[64, 25, 12, 22, 11, 90, 5]`

Hasil pengurutan:

```text
Data awal : [64, 25, 12, 22, 11, 90, 5]
Bubble    : [5, 11, 12, 22, 25, 64, 90]
Quick     : [5, 11, 12, 22, 25, 64, 90]
Selection : [5, 11, 12, 22, 25, 64, 90]
Insertion : [5, 11, 12, 22, 25, 64, 90]
Shell     : [5, 11, 12, 22, 25, 64, 90]
Merge     : [5, 11, 12, 22, 25, 64, 90]
```

## Kesimpulan

Berdasarkan seluruh program yang telah dibuat, keenam algoritma memiliki cara kerja yang berbeda dalam mengurutkan data. Bubble Sort melakukan pertukaran elemen bersebelahan, Insertion Sort menyisipkan elemen ke posisi yang tepat, Selection Sort mencari nilai terkecil, Merge Sort membagi dan menggabungkan data, Quick Sort menggunakan pivot, sedangkan Shell Sort menggunakan jarak atau *gap* tertentu.

Meskipun menggunakan metode yang berbeda, keenam algoritma tersebut menghasilkan susunan data yang sama, yaitu dari nilai terkecil hingga terbesar. Program `Sorting.java` menggabungkan seluruh algoritma sehingga proses dan hasil pengurutan dapat dilihat secara langsung dalam satu program.
