# LAPORAN PRAKTIKUM PEMROGRAMAN BERORIENTASI OBJEK (PBO)

## Topik Praktikum

**Fungsi Impor dan Upload Data CSV ke PostgreSQL Berbasis Java Desktop**

Laporan praktikum ini mendokumentasikan implementasi fitur untuk mengimpor (upload) data dari file **CSV** (Comma Separated Values) langsung ke dalam basis data **PostgreSQL** melalui aplikasi **Java Desktop** (diasumsikan menggunakan Swing/JFrame).

---

## Detail Laporan

| Kategori | Detail |
| :--- | :--- |
| **Mata Kuliah** | Pemrograman Berorientasi Objek (PBO) |
| **Dosen Pengampu** | Bayu Adhi Nugroho, Ph.D. |
| **Penyusun** | Husain Asrarillah (09020624035) |
| **Program Studi** | Sistem Informasi |
| **Fakultas** | Sains dan Teknologi |
| **Universitas** | Universitas Islam Negeri Sunan Ampel Surabaya |
| **Tahun** | 2025 |

---

## 💻 Implementasi Fungsi Upload Data CSV

Bagian ini menjelaskan langkah-langkah implementasi dan pengujian fungsi *upload* data CSV pada *form* **JFrame DataKomik**.

### Langkah-langkah Implementasi

1.  **Menambahkan Button:** Tambahkan komponen *button* (misalnya: **"Upload"**) pada desain **JFrame DataKomik**.
    <img width="799" height="703" alt="image" src="https://github.com/user-attachments/assets/5fa733b8-fbf3-4bb7-8397-2e77a057b7f0" />

2.  **Menambahkan Source Code:** Berikan *source code* (logika pemrograman) pada *event* klik (*Action Performed*) dari *button* **"Upload"** untuk menangani pembacaan file CSV dan koneksi ke database PostgreSQL.
    * *(Kode ini bertanggung jawab untuk membuka dialog pemilihan file, membaca data dari CSV baris per baris, dan menjalankan perintah SQL `INSERT` untuk setiap baris data.)*

### Langkah-langkah Pengujian

1.  **Siapkan File CSV:** Pastikan Anda memiliki **file CSV** yang format datanya sesuai dengan struktur tabel di database PostgreSQL.
    <img width="728" height="399" alt="image" src="https://github.com/user-attachments/assets/19028f28-32da-4064-82a1-3e3f45a6cc38" />

2.  **Running Program:** Coba jalankan program aplikasi Java Desktop tersebut.
    <img width="647" height="571" alt="image" src="https://github.com/user-attachments/assets/dc8689b9-345c-4fa7-8a1c-08a56bcaa23c" />

3.  **Uji Button Upload:** Klik *button* **"Upload"**, lalu cari dan pilih **file .CSV** yang sudah disiapkan.
    <img width="630" height="446" alt="image" src="https://github.com/user-attachments/assets/89b9ed0d-ccb3-4b09-a5b0-019050043fae" />

4.  **Proses Impor:** Klik **Open**. Data dari file CSV akan diproses dan otomatis masuk ke dalam database PostgreSQL yang terhubung.
    <img width="605" height="529" alt="image" src="https://github.com/user-attachments/assets/6e03187e-8c80-45fe-8093-b3d51c9bdcc1" />

5.  **Verifikasi:** Cek tabel; data seharusnya sudah masuk tanpa perlu dimasukkan secara manual melalui antarmuka program atau *tool* database.
     <img width="601" height="526" alt="image" src="https://github.com/user-attachments/assets/62d95b8f-83c0-402c-82c2-20d029e62026" />


---
```
