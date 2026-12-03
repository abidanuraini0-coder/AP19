
# CharacterManager v0.6 - TP14

## Informasi Proyek

- Mata Kuliah: Pemrograman Java Visual
- Versi: v0.6
- Bahasa: Java
- JDK: 17
- GUI: Java Swing
- Package: com.unpri.charactermanager

## Deskripsi

CharacterManager merupakan aplikasi desktop berbasis Java Swing
untuk mengelola karakter game. Pada TP14, aplikasi dikembangkan
dengan menambahkan form input, validasi nama, validasi level,
dan validasi berlapis antara View dan Model.

## Fitur

1. Menambahkan karakter baru.
2. Memilih role WARRIOR, MAGE, ARCHER, dan HEALER.
3. Memilih level 1 sampai 99.
4. Mencegah nama kosong dan duplikat.
5. Mencegah format nama yang tidak sesuai.
6. Membatasi jumlah karakter maksimal 20.
7. MAGE tidak boleh memiliki level lebih dari 60.
8. Menampilkan karakter baru secara langsung.
9. Menampilkan HP, Attack, dan Mana.
10. Menggunakan tema gelap.

## Aturan Validasi

| Aturan | Lapisan | Alasan |
|---|---|---|
| Nama wajib diisi | View | Memberikan umpan balik sebelum penyimpanan |
| Nama maksimal 20 karakter | View | Memeriksa input sebelum dikirim |
| Format nama | View | Berhubungan dengan format penulisan |
| Nama tidak boleh duplikat | View dan Model | Menjaga keunikan data |
| Level 1-99 | Model | Menjaga integritas objek |
| MAGE maksimal level 60 | Model | Aturan bisnis karakter |
| Maksimal 20 karakter | Model | Aturan pengelolaan data |

## Hasil Pengujian

| No. | Input | Hasil Diharapkan | Hasil Nyata | Lapisan |
|---|---|---|---|---|
| 1 | Nama kosong | Ditolak | Isi setelah pengujian | View |
| 2 | Nama Arjuna | Ditolak | Isi setelah pengujian | View |
| 3 | Nama verlon   | Ditolak | Isi setelah pengujian | View |
| 4 | Nama lebih dari 20 karakter | Ditolak | Isi setelah pengujian | View |
| 5 | Nama merlin | Ditolak | Isi setelah pengujian | View |
| 6 | WARRIOR level 0 | Ditolak | Isi setelah pengujian | Model |
| 7 | MAGE level 61 | Ditolak | Isi setelah pengujian | Model |
| 8 | WARRIOR level 5 | Berhasil | Isi setelah pengujian | View dan Model |
| 9 | Karakter ke-21 | Ditolak | Isi setelah pengujian | Model |

## Screenshot TP14

### 1. Error Nama Kosong

Simpan screenshot dengan nama:
`screenshot/error-nama-kosong.png`

![Error nama kosong](![alt text](<no name.png>)

### 2. Error Nama Duplikat

Simpan screenshot dengan nama:
`screenshot/error-nama-duplikat.png`

![Error nama duplikat](![alt text](doublee.png)

### 3. Berhasil Menambahkan Karakter

Simpan screenshot dengan nama:
`screenshot/sukses-karakter-baru.png`

![Karakter baru](![alt text](7.png)

## Kompromi Sementara

Pada sprint ini, ActionListener masih digunakan secara minimal
untuk menangani tombol penambahan karakter dan interaksi form.
Selain itu, View masih memanggil CharacterManager secara langsung
melalui CharacterFormPanel. Pendekatan ini digunakan agar integrasi
form dan model dapat berjalan dengan sederhana. Pada pengembangan
selanjutnya, pemisahan tanggung jawab dapat dilakukan melalui
Controller sehingga View tidak perlu mengelola proses bisnis secara
langsung.

## Analisis Bagian D

Dokumen Google Docs:
https://docs.google.com/document/d/1VOXfsVODG2YVFDZ2zxo_70cmanVuiSaA-zM-aR3g1qI/edit?usp=sharing

