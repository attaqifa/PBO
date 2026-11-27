# Laporan Praktikum Pemrograman Berbasis Objek

## Pertemuan 13 - Database dengan JDBC dan MySQL

## Identitas Mahasiswa

- Nama · Attaqi Fadhil Arifianto
- NIM · 254107020039
- Kelas · TI - 2G
- Repository · https://github.com/attaqifa/PBO

## Struktur Source

Proyek `perpustakaan-gui` berada di folder `jobsheet13`. `DBHelper` membuka koneksi dan `Kategori` serta `Buku` menjalankan query JDBC. Package `frontend` memuat kedua form dari Pertemuan 12, `TestBackend`, dan `TestKoneksi`.

Untuk menjalankan proyek, hidupkan MySQL lokal dan impor `dbperpus.sql` ke database praktikum. Impor ulang menghapus isi tabel `kategori` dan `buku` sebelum mengisi data awal. Driver Connector/J ada di `lib/mysql-connector-j.jar`. Pilih class yang ingin dijalankan di NetBeans dan tekan **Run File** (Shift+F6).

`DBHelper` memakai `jdbc:mysql://localhost:3306/dbperpus` secara bawaan. Pengujian memakai MySQL 8.4.3 dari Laragon pada port lokal 33314. Alamat, pengguna, dan kata sandi bisa disesuaikan lewat properti Java `db.url`, `db.user`, dan `db.password`.

## Langkah 1 - Database dan JOIN

Setelah impor, tabel `kategori` dan `buku` masing-masing berisi tiga baris. Query JOIN menampilkan kategori setiap buku.

```text
Timun Mas       | Novel
Aljabar Linier  | Referensi
Bintang Terang  | Novel
```

## Langkah 2 - Uji Koneksi

`TestKoneksi` membuka koneksi lewat `DBHelper` dan menampilkan nama database. Blok try-with-resources menutup koneksi saat pengujian selesai.

![Keluaran TestKoneksi](Image/test-koneksi.png)

## Langkah 3-4 - Baca dan Tulis Kategori

`TestBackend` menampilkan hasil yang sama seperti Pertemuan 12.

```text
1 Novel
2 Referensi
3 Komik
Timun Mas - Novel
```

Setelah keterangan Referensi diubah pada database, form membaca nilai baru saat dibuka. Kategori Majalah mendapat ID 4 dan masih muncul saat form ditutup lalu dibuka lagi. Nama `Sci-fi's` juga tersimpan lengkap dengan tanda petiknya.

## Langkah 5 - Penanganan Foreign Key

Saat saya memilih Novel dan mengonfirmasi penghapusan, MySQL menolak operasi karena Timun Mas dan Bintang Terang masih memakai kategori itu. Form menampilkan dialog, dan Novel tetap ada di tabel. Komik berhasil dihapus karena tak ada buku yang memakainya.

![Dialog foreign key pada FrmKategori](Image/frmkategori-foreign-key.png)

## Tugas Mandiri - Buku ke Database

`Buku.java` memakai JOIN untuk mengisi objek `Buku` beserta `Kategori` dari satu baris hasil query. `save()` memakai ID kategori dari objek yang dipilih di form, dan `getById()`, `getAll()`, serta `search()` tetap dipanggil dengan cara yang sama oleh `FrmBuku`.

Saya menambah Algoritma Dasar dalam kategori Referensi. Buku masih muncul saat form dibuka lagi. Sesudah kategori diubah menjadi Novel, kolom Kategori ikut berubah. Buku tersebut kemudian dihapus. Tangkapan layar berikut diambil setelah pengujian selesai, sebelum data awal dipulihkan.

![Tabel kategori setelah pengujian](Image/phpmyadmin-kategori.png)

![Tabel buku setelah pengujian](Image/phpmyadmin-buku.png)

## Jawaban Pertanyaan

a. `PreparedStatement` memisahkan nilai parameter dari teks SQL lewat tanda `?`. Jika nama `Sci-fi's` langsung disambung ke SQL di dalam tanda petik tunggal, petik di tengah nama akan menutup literal terlalu cepat dan query gagal.

b. Abstraksi memungkinkan form memakai backend lewat method publik seperti `ArrayList<Kategori> getAll()`, `void save()`, dan `void delete()` di `Kategori.java`. Tanda tangan yang sama membuat pemanggilan di form tetap berlaku saat isi method beralih ke JDBC.

c. Koneksi baru mudah dikelola karena tiap operasi membuka koneksi sendiri dan try-with-resources menutupnya setelah selesai. Membuka koneksi berkali-kali menambah waktu saat banyak operasi dilakukan berurutan.
