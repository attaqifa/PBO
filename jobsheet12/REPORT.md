# Laporan Praktikum Pemrograman Berbasis Objek

## Pertemuan 12 - GUI dan Event Handling

## Identitas Mahasiswa

- Nama · Attaqi Fadhil Arifianto
- NIM · 254107020039
- Kelas · TI - 2G
- Repository · https://github.com/attaqifa/PBO

## Struktur Source

Proyek `perpustakaan-gui` berada di folder `jobsheet12`. Package `backend` berisi `Kategori` dan `Buku` dari starter. Package `frontend` berisi `TestBackend`, `FrmKategori`, dan `FrmBuku`. Kedua form punya berkas `.form` untuk tab Design di NetBeans.

Buka `perpustakaan-gui` di NetBeans. Pilih `TestBackend.java`, `FrmKategori.java`, atau `FrmBuku.java`, lalu jalankan dengan **Run File** (Shift+F6).

## Langkah 1 - Uji Backend

```text
1 Novel
2 Referensi
3 Komik
Timun Mas - Novel
```

`TestBackend` membaca tiga kategori dari memori. Buku Timun Mas punya objek `Kategori` bernama Novel.

## Langkah 2-5 - FrmKategori

Saat form dibuka, tabel berisi Novel, Referensi, dan Komik. Tambah Baru mengembalikan ID ke 0. Saat Majalah disimpan, ID berubah menjadi 4. Simpan lagi dengan nama Majalah Anak mengubah baris yang sama. Mengisi Nama dengan spasi menampilkan pesan "Nama kategori wajib diisi."

Klik baris Referensi mengisi ID, nama, dan keterangannya. Perubahan keterangan masuk ke tabel setelah Simpan. Pada dialog konfirmasi hapus, pilihan No mempertahankan Majalah Anak dan pilihan Yes menghapusnya. Pencarian `novel` menyisakan satu baris. Mengosongkan kata kunci menampilkan semua kategori lagi.

![FrmKategori saat pencarian novel](Image/frmkategori-cari.png)

![Dialog saat Hapus ditekan tanpa memilih baris](Image/frmkategori-dialog.png)

## Tugas Mandiri - FrmBuku

Tabel menampilkan ID, Kategori, Judul, Penulis, dan Penerbit. Sel tabel terkunci. `JComboBox<Kategori>` menyimpan objek kategori, dan `toString()` menampilkan nama kategorinya. Saat baris diklik, `equals()` mencocokkan kategori dari buku dengan pilihan di combo box lewat ID.

Saya menambah Algoritma Dasar dengan kategori Referensi, mengubah kategori menjadi Novel, lalu mencarinya lewat nama penerbit. Judul kosong memunculkan dialog validasi. Setelah penghapusan dikonfirmasi, buku hilang dari tabel.

![FrmBuku dengan hasil pencarian berdasarkan penerbit](Image/frmbuku.png)

## Jawaban Pertanyaan

a. `btnSimpan` adalah event source yang mengirim `ActionEvent` saat diklik. `ActionListener` menerima event itu dan meneruskannya ke `btnSimpanActionPerformed()`, handler yang memvalidasi form dan menyimpan data. NetBeans dapat menulis ulang `initComponents()` saat desain berubah, jadi isi handler ditulis di luar blok itu.

b. `tampilkanData()` membaca ulang data terbaru dari backend, termasuk ID yang baru dibuat. Cara yang sama juga menampilkan hasil update tanpa membuat baris ganda di tabel.

c. Form tetap memanggil method seperti `getAll()` dan `save()` selama tanda tangan dan hasilnya sama. Di Pertemuan 13, `FrmKategori` perlu menangani pesan ketika database menolak penghapusan kategori yang masih dipakai buku.
