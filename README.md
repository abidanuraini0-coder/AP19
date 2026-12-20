# Character Manager

## TP12 / Sprint #5 — Layout, UI Responsif, dan Analisis MVC

Aplikasi Character Manager dibuat menggunakan Java Swing untuk menampilkan daftar karakter beserta informasi role, level, HP, attack, mana, dan statistik karakter.

## 1. Dokumentasi Tampilan Aplikasi

Berikut adalah screenshot aplikasi yang sudah tersedia sebagai bukti tampilan program.

### Screenshot 1 — Tampilan aplikasi

<img width="528" height="370" alt="Tampilan aplikasi Character Manager" src="https://github.com/user-attachments/assets/1080ec67-9d35-4fbc-b808-6515ff83fe08" />

### Screenshot 2 — Tampilan daftar dan informasi karakter

<img width="725" height="826" alt="Screenshot tampilan Character Manager" src="https://github.com/user-attachments/assets/adb4f1d1-74de-443f-990a-9059a7905058" />

### Screenshot 3 — Tampilan aplikasi pada ukuran jendela berbeda

<img width="1117" height="602" alt="Screenshot pengujian tampilan Character Manager" src="https://github.com/user-attachments/assets/9279e1ab-3cd6-4b3d-87d7-02d8eb431225" />

## 2. Struktur Panel Bersarang

Tampilan aplikasi disusun menggunakan beberapa JPanel yang ditempatkan secara bertingkat agar setiap bagian memiliki fungsi yang jelas. Panel utama menggunakan BorderLayout dan dibagi menjadi empat area:

- NORTH: header yang menampilkan judul aplikasi dan jumlah karakter, serta panel statistik.
- CENTER: daftar kartu karakter yang ditempatkan di dalam JScrollPane.
- EAST: legenda role karakter.
- SOUTH: status bar yang menampilkan jumlah karakter dan status aplikasi.

Panel header juga menggunakan BorderLayout. Di dalamnya terdapat panel statistik dengan GridLayout(1, 2, 12, 0) untuk menampilkan total karakter dan rata-rata level secara berdampingan.

Daftar karakter menggunakan GridLayout(0, 1, 0, 8) agar kartu tersusun satu kolom dengan jarak yang konsisten. Daftar tersebut dibungkus oleh JScrollPane, sehingga pengguna tetap dapat melihat seluruh karakter ketika jumlah kartu melebihi ruang yang tersedia.

## 3. Alasan Pemilihan Layout

Layout utama menggunakan BorderLayout karena dapat membagi jendela menjadi beberapa area dengan posisi yang jelas. Untuk panel statistik dipilih GridLayout karena dua informasi perlu ditampilkan berdampingan dengan ukuran yang konsisten.

Alternatif yang tidak dipilih untuk panel statistik adalah FlowLayout. FlowLayout menyusun komponen mengikuti ruang yang tersedia, sehingga posisi komponen dapat berubah ketika ukuran panel berubah. GridLayout lebih sesuai untuk dua informasi statistik yang ingin ditampilkan secara sejajar.

## 4. Tabel Pengamatan Resize

Pengaturan ukuran dan perilaku komponen pada kode digunakan sebagai dasar pengamatan berikut. Jendela memiliki ukuran minimum 560 × 380 piksel. Area daftar karakter memiliki ukuran preferensi 460 × 280 piksel, sedangkan panel legenda memiliki lebar preferensi 155 piksel.

| Kondisi ukuran jendela | Perilaku tampilan |
|---|---|
| Ukuran minimum (560 × 380) | Jendela tidak dapat diperkecil melewati ukuran minimum. Daftar karakter tetap menyediakan scroll vertikal jika isi tidak muat. |
| Jendela diperlebar | Area utama di bagian CENTER memperoleh ruang tambahan. Panel legenda tetap berada di sisi kanan. |
| Jendela diperbesar ke arah tinggi | Ruang vertikal daftar karakter bertambah. Jika seluruh kartu belum terlihat, scroll vertikal tetap tersedia. |
| Jumlah karakter melebihi ruang daftar | Pengguna dapat menggulir daftar melalui scrollbar vertikal. Scrollbar horizontal dinonaktifkan. |

Catatan: tabel ini menjelaskan perilaku yang ditetapkan oleh konfigurasi layout pada kode. Cocokkan kembali dengan hasil saat aplikasi dijalankan pada ukuran jendela tersebut sebelum mengumpulkannya sebagai hasil pengamatan langsung.

## 5. Analisis Alur Program (MVC)

Pada implementasi saat ini, pemisahan kode terlihat melalui bagian model dan view, dengan kelas utama sebagai titik awal program.

### Model

- Character.java menyimpan data karakter seperti nama, tipe, level, HP, attack, dan mana.
- CharacterManager.java mengelola kumpulan karakter, pencarian, penghapusan, filter tipe, dan perhitungan rata-rata level.
- CharacterType.java berisi jenis atau role karakter.

### View

- MainWindow.java bertanggung jawab membangun tampilan Swing, termasuk header, statistik, daftar kartu, legenda role, dan status bar.
- AppTheme.java mengatur warna, font, dan tampilan komponen.

### Titik awal program

- Main.java membuat objek CharacterManager, memasukkan data contoh, lalu membuka MainWindow melalui SwingUtilities.invokeLater().

Alur singkat:

Main.java menyiapkan data melalui Model → data karakter dikirim ke MainWindow → View menampilkan data kepada pengguna.

Pada kode yang ada di branch ini belum terdapat kelas Controller yang berdiri sendiri. Karena itu, implementasi lebih tepat dijelaskan sebagai pemisahan Model dan View dengan kelas Main sebagai penghubung awal, bukan MVC tiga lapis yang sepenuhnya terpisah.

## 6. Kesimpulan

Penggunaan panel bersarang, BorderLayout, GridLayout, dan JScrollPane membuat tampilan Character Manager lebih terstruktur. Ukuran minimum jendela membantu menjaga batas tampilan, sedangkan JScrollPane memungkinkan daftar karakter tetap dapat diakses ketika ruang tampilan terbatas.

## Referensi Dokumentasi

[Dokumen pendukung](https://docs.google.com/document/d/1yAu_Nk9J4WQQY0r91mKeXa9SgXq3VR4turJsMSH1nkA/edit?usp=sharing)
