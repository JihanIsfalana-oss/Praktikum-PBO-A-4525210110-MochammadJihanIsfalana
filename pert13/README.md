# Praktikum PBO A — Pertemuan 13

## Identitas

- **Nama:** Mochammad Jihan Isfalana
- **NPM:** 4525210110
- **Kelas:** A
- **Judul:** Menelusuri dan Memodifikasi Aplikasi Laravel

## 1. Panduan instalasi

Proyek Laravel berada di `after/PerpustakaanUnivPancasilaApp`. Pastikan PHP
8.3 atau lebih baru, Composer, MySQL Server, dan ekstensi `pdo_mysql` PHP
tersedia. Jalankan MySQL, lalu buat database kosong terlebih dahulu, misalnya:

```sql
CREATE DATABASE perpustakaan_up;
```

Jalankan perintah berikut dari PowerShell, dari root repository:

```powershell
cd .\pert13\after\PerpustakaanUnivPancasilaApp
composer install
if (!(Test-Path .env)) { Copy-Item .env.example .env }
```

Pastikan nilai `DB_HOST`, `DB_PORT`, `DB_DATABASE`, `DB_USERNAME`, dan
`DB_PASSWORD` di `.env` sesuai konfigurasi MySQL lokal Anda. Contoh pada
`.env.example` menggunakan database `perpustakaan_up`, user `root`, dan
password kosong; ganti nilainya bila berbeda. Lalu jalankan:

```powershell
php artisan key:generate
php artisan migrate --seed
```

[`config/database.php`](after/PerpustakaanUnivPancasilaApp/config/database.php)
menyediakan konfigurasi koneksi MySQL. `.env.example` sudah memilih MySQL
sebagai koneksi default.
Seeder menyediakan data contoh pengguna, kategori, penerbit, buku, dan
peminjaman.

## 2. Panduan menjalankan Laravel

Dari folder proyek Laravel yang sama:

```powershell
php artisan serve
```

Server berjalan di `http://127.0.0.1:8000`. Endpoint API memiliki awalan
`/api`, sesuai konfigurasi routing pada
[`bootstrap/app.php`](after/PerpustakaanUnivPancasilaApp/bootstrap/app.php).

## 3. Source route API

Semua deklarasi API terdapat di
[`routes/api.php`](after/PerpustakaanUnivPancasilaApp/routes/api.php).
Laravel menambahkan prefix `/api` secara otomatis.

| Method | Endpoint | Akses | Fungsi |
|---|---|---|---|
| POST | `/api/login` | Publik | Membuat token Sanctum |
| GET | `/api/books` | Publik | Daftar buku; mendukung pencarian `?search=Laravel` |
| GET | `/api/books/{book}` | Publik | Detail satu buku |
| GET | `/api/user` | Bearer token | Data pengguna yang sedang masuk |
| POST | `/api/logout` | Bearer token | Menghapus token aktif |
| POST | `/api/books` | Bearer token | Menambah buku |
| PUT | `/api/books/{book}` | Bearer token | Memperbarui buku |
| DELETE | `/api/books/{book}` | Bearer token | Menghapus buku |
| GET | `/api/borrowings` | Bearer token | Daftar peminjaman |
| POST | `/api/borrowings` | Bearer token | Mencatat peminjaman |
| GET | `/api/borrowings/{borrowing}` | Bearer token | Detail peminjaman |

Logika endpoint ada pada
[`AuthController.php`](after/PerpustakaanUnivPancasilaApp/app/Http/Controllers/Api/AuthController.php),
[`BookController.php`](after/PerpustakaanUnivPancasilaApp/app/Http/Controllers/Api/BookController.php),
dan [`BorrowingController.php`](after/PerpustakaanUnivPancasilaApp/app/Http/Controllers/Api/BorrowingController.php).

## 4. Pengujian dan dokumentasi API menggunakan Postman

Bagian ini menjelaskan cara menguji endpoint dan menyiapkan dokumentasi API
melalui Postman. Respons di bawah adalah **hasil yang diharapkan berdasarkan
source code**; jalankan request sendiri untuk memperoleh hasil aktual dan
screenshot sebagai bukti praktikum.

### 4.1 Persiapan

1. Pastikan MySQL aktif, database sudah dimigrasi dan di-seed, serta Laravel
   berjalan dengan `php artisan serve`.
2. Buka Postman, buat **Environment** bernama `Laravel Perpustakaan - Local`.
   Tambahkan variabel berikut:

   | Variable | Initial value | Current value |
   |---|---|---|
   | `base_url` | `http://127.0.0.1:8000` | `http://127.0.0.1:8000` |
   | `token` | kosong | kosong |
   | `book_id` | kosong | kosong |
   | `borrowing_id` | kosong | kosong |

   Pilih environment tersebut dari pemilih environment Postman. `token`,
   `book_id`, dan `borrowing_id` akan diisi otomatis oleh test script setelah
   request terkait berhasil.
3. Buat Collection bernama **Praktikum 13 - API Perpustakaan** dengan
   description: `Pengujian REST API aplikasi perpustakaan Laravel 13. Base URL: {{base_url}}. Jalankan hanya pada database lokal untuk praktikum.`
4. Di pengaturan Authorization collection, pilih **Bearer Token** dan isi
   `{{token}}`. Request login dan endpoint publik dapat menggunakan **No Auth**
   pada tingkat request. Pastikan setiap request memakai header
   `Accept: application/json`; untuk body JSON pilih **Body > raw > JSON**.

### 4.2 Buat request dan uji endpoint

Buat folder **Autentikasi**, **Buku**, dan **Peminjaman** di collection.
Atur URL dengan `{{base_url}}`, misalnya
`{{base_url}}/api/books`. Tambahkan setiap request sesuai tabel berikut.

| Folder | Method dan URL | Authorization | Hasil yang diuji |
|---|---|---|---|
| Autentikasi | `POST {{base_url}}/api/login` | No Auth | Kredensial benar: **200**, `success: true`, token tersedia di `data.access_token`. Email/password tidak cocok: **401**; field wajib tidak valid/kosong: **422**. |
| Autentikasi | `GET {{base_url}}/api/user` | Bearer `{{token}}` | **200** dan respons berisi pengguna yang sesuai dengan token. Tanpa token: **401**. |
| Autentikasi | `POST {{base_url}}/api/logout` | Bearer `{{token}}` | **200**, `success: true`; token yang dipakai untuk logout menjadi tidak berlaku. Jalankan terakhir. |
| Buku | `GET {{base_url}}/api/books` | No Auth | **200**, `success: true`, `data` berupa daftar buku. |
| Buku | `GET {{base_url}}/api/books?search=Laravel` | No Auth | **200**; daftar hasil pencarian judul, penulis, atau kode buku. |
| Buku | `GET {{base_url}}/api/books/1` | No Auth | **200** dan data buku beserta relasi kategori/penerbit. ID tidak ada: **404**. |
| Buku | `POST {{base_url}}/api/books` | Bearer `{{token}}` | **201** dan buku baru tersimpan. Data wajib yang tidak valid: **422**. |
| Buku | `PUT {{base_url}}/api/books/{{book_id}}` | Bearer `{{token}}` | **200** dan data buku telah diperbarui. |
| Buku | `DELETE {{base_url}}/api/books/{{book_id}}` | Bearer `{{token}}` | **200** dan pesan buku berhasil dihapus. Jalankan setelah pengujian GET/PUT buku uji. |
| Peminjaman | `GET {{base_url}}/api/borrowings` | Bearer `{{token}}` | **200** dan `data` berupa daftar peminjaman. |
| Peminjaman | `POST {{base_url}}/api/borrowings` | Bearer `{{token}}` | **201**; validasi gagal atau stok tidak cukup: **422**. |
| Peminjaman | `GET {{base_url}}/api/borrowings/1` | Bearer `{{token}}` | **200** dan detail peminjaman dengan item buku. ID tidak ada: **404**. |

### 4.3 Body request

**Login** — gunakan akun seeder lokal:

```json
{
  "email": "admin@univpancasila.ac.id",
  "password": "password123"
}
```

**Tambah buku** — gunakan kategori dan penerbit yang tersedia di database hasil
seeder. `{{$timestamp}}` adalah dynamic variable Postman agar kode dan ISBN
berbeda pada setiap percobaan:

```json
{
  "category_id": 1,
  "publisher_id": 1,
  "kode_buku": "UJI-{{$timestamp}}",
  "isbn": "978-602-{{$timestamp}}",
  "judul": "Buku Uji Praktikum",
  "penulis": "Penulis Uji",
  "tahun_terbit": "2026",
  "lokasi_rak": "Rak Uji Postman",
  "stok_total": 2,
  "stok_tersedia": 2,
  "sinopsis": "Data uji dari Postman"
}
```

**Perbarui buku** — `PUT /api/books/{{book_id}}` menerima data parsial:

```json
{
  "lokasi_rak": "Rak Uji Postman - Diperbarui"
}
```

**Catat peminjaman** — sesuaikan `user_id` dan `book_id` dengan data yang ada
di database hasil seeder. Request ini mengurangi `stok_tersedia`; gunakan
database lokal praktikum dan pastikan stok cukup:

```json
{
  "user_id": 6,
  "tanggal_pinjam": "2030-01-01",
  "tanggal_jatuh_tempo": "2030-01-08",
  "catatan": "Uji endpoint melalui Postman",
  "items": [
    {
      "book_id": 1,
      "jumlah": 1
    }
  ]
}
```

### 4.4 Tambahkan assertion pada tab Scripts > Post-response

Tambahkan script berikut pada request login agar test memeriksa respons dan
menyimpan token secara otomatis ke environment:

```javascript
pm.test("Login berhasil dan token tersedia", function () {
    pm.response.to.have.status(200);
    const body = pm.response.json();
    pm.expect(body.success).to.eql(true);
    pm.expect(body.data.access_token).to.be.a("string").and.not.empty;
    pm.environment.set("token", body.data.access_token);
});
```

Untuk request **POST buku**, gunakan assertion ini agar ID buku hasil create
disimpan untuk request GET, PUT, dan DELETE:

```javascript
pm.test("Buku berhasil dibuat", function () {
    pm.response.to.have.status(201);
    const body = pm.response.json();
    pm.expect(body.success).to.eql(true);
    pm.expect(body.data.id).to.exist;
    pm.environment.set("book_id", body.data.id);
});
```

Untuk **GET buku**, **GET daftar peminjaman**, atau request sukses lain, cek
status dan bentuk respons sesuai endpoint:

```javascript
pm.test("Respons API berhasil", function () {
    pm.response.to.have.status(200);
    const body = pm.response.json();
    pm.expect(body.success).to.eql(true);
    pm.expect(body).to.have.property("data");
});
```

Endpoint `GET /api/user` mengembalikan objek pengguna secara langsung, bukan
format `success` dan `data`. Gunakan assertion khusus berikut:

```javascript
pm.test("Token dikenali dan data pengguna dikembalikan", function () {
    pm.response.to.have.status(200);
    const body = pm.response.json();
    pm.expect(body).to.have.property("id");
    pm.expect(body).to.have.property("email");
});
```

Pada **POST peminjaman**, simpan ID hasil transaksi untuk request detail:

```javascript
pm.test("Peminjaman berhasil dibuat", function () {
    pm.response.to.have.status(201);
    const body = pm.response.json();
    pm.expect(body.success).to.eql(true);
    pm.environment.set("borrowing_id", body.data.id);
});
```

Ganti URL request detail menjadi
`{{base_url}}/api/borrowings/{{borrowing_id}}`. Untuk request **PUT** dan
**DELETE** buku, periksa status **200** dan `success: true`. Untuk menguji
validasi, kirim POST buku tanpa salah satu field wajib, lalu pastikan status
**422** dan respons memiliki object `errors`. Untuk menguji autentikasi,
jalankan salah satu endpoint terlindungi dengan Authorization **No Auth** dan
pastikan status **401**.

Simpan pengujian negatif sebagai request terpisah (misalnya di folder
**Skenario negatif**) agar respons **401/422** memang dianggap hasil yang
diharapkan, bukan kegagalan request sukses. Pada request login dengan
kredensial salah, assertion yang sesuai adalah:

```javascript
pm.test("Kredensial salah ditolak", function () {
    pm.response.to.have.status(401);
    const body = pm.response.json();
    pm.expect(body.success).to.eql(false);
});
```

### 4.5 Jalankan pengujian dan susun dokumentasi

1. Jalankan request **Login** terlebih dahulu, lalu endpoint publik dan
   endpoint terautentikasi. Di setiap respons, periksa status HTTP, body, serta
   hasil **Test Results** pada Postman.
2. Untuk menguji berurutan, pilih menu collection **Run** (Collection Runner).
   Jalankan login lebih dahulu agar `{{token}}` tersimpan. Periksa urutan
   request; tempatkan logout paling akhir karena token akan dihapus.
3. Tambahkan **Description** pada collection, setiap folder, dan setiap
   request: jelaskan tujuan, autentikasi, header, parameter, contoh body, serta
   respons sukses/gagal. Simpan request dan contoh respons aktual dari tab
   **Examples** bila ingin menampilkannya dalam dokumentasi.
4. Buka tampilan dokumentasi collection (**View documentation**) untuk
   memeriksa susunan endpoint. Gunakan **Publish** hanya jika memang perlu
   membagikan dokumentasi; periksa agar tidak memuat token, password, atau
   data pribadi. Untuk pengumpulan praktikum, lampirkan screenshot request,
   response, dan hasil test Postman sesuai instruksi dosen.

### 4.6 Hasil pengujian yang benar-benar dijalankan

Pengujian request langsung ke server lokal berhasil dijalankan melalui Postman
pada 1 Desember 2026. Hasil yang teramati:

| Request | Hasil aktual | Catatan |
|---|---|---|
| `GET /api/books` | **200 OK**, 148 ms | `success: true`; daftar berisi 10 buku seed. |
| `GET /api/books?search=Laravel` | **200 OK**, 10.644 ms | `success: true`; hasil berisi satu buku yang cocok. Waktu respons ini terukur pada percobaan tersebut dan dapat berbeda saat dijalankan ulang. |
| `GET /api/books/1` | **200 OK**, 144 ms | `success: true`; data buku dilengkapi kategori dan penerbit. |
| `GET /api/user` tanpa token | **401 Unauthorized**, 565 ms | Sesuai middleware `auth:sanctum`; body berisi pesan `Unauthenticated.` |
| `GET /api/books/999999` | **404 Not Found**, 173 ms | Buku tidak ditemukan. Respons memuat detail exception Laravel karena `APP_DEBUG=true` pada konfigurasi lokal. |

### 4.7 Detail request dan response aktual

Semua request berikut dikirim ke `http://127.0.0.1:8000` dengan header
`Accept: application/json`. Request GET tidak memiliki body.

#### A. Daftar seluruh buku

**Request**

```http
GET /api/books HTTP/1.1
Host: 127.0.0.1:8000
Accept: application/json
```

**Response aktual — 200 OK**

Body memiliki `success: true` dan `data` berupa array berisi **10 buku**.
Berikut cuplikan elemen pertama; sembilan elemen lainnya juga terdapat pada
response Postman:

```text
{
  "success": true,
  "data": [
    {
      "id": 1,
      "kode_buku": "UP-TI-001",
      "judul": "Pemrograman Web Modern dengan Laravel",
      "penulis": "Budi Raharjo",
      "category": { "nama_kategori": "Ilmu Komputer & Informatika" },
      "publisher": { "nama_penerbit": "Penerbit Informatika" }
    },
    ... 9 data buku lainnya ...
  ]
}
```

#### B. Pencarian buku

**Request**

```http
GET /api/books?search=Laravel HTTP/1.1
Host: 127.0.0.1:8000
Accept: application/json
```

**Response aktual — 200 OK**

Pencarian mengembalikan satu buku yang cocok. Berikut cuplikan field utama dari
response:

```text
{
  "success": true,
  "data": [
    {
      "id": 1,
      "kode_buku": "UP-TI-001",
      "judul": "Pemrograman Web Modern dengan Laravel",
      "category": { "nama_kategori": "Ilmu Komputer & Informatika" },
      "publisher": { "nama_penerbit": "Penerbit Informatika" }
    }
  ]
}
```

#### C. Detail buku dengan ID 1

**Request**

```http
GET /api/books/1 HTTP/1.1
Host: 127.0.0.1:8000
Accept: application/json
```

**Response aktual — 200 OK**

```json
{
  "success": true,
  "data": {
    "id": 1,
    "category_id": 1,
    "publisher_id": 1,
    "kode_buku": "UP-TI-001",
    "isbn": "978-623-7131-55-7",
    "judul": "Pemrograman Web Modern dengan Laravel",
    "penulis": "Budi Raharjo",
    "tahun_terbit": "2024",
    "lokasi_rak": "Rak A-01 Lt. 2",
    "stok_total": 10,
    "stok_tersedia": 9,
    "cover_image": null,
    "sinopsis": "Panduan lengkap membangun aplikasi web menggunakan framework Laravel dan MySQL.",
    "created_at": "2026-12-01T05:01:18.000000Z",
    "updated_at": "2026-12-01T05:01:18.000000Z",
    "category": {
      "id": 1,
      "kode_kategori": "KAT-001",
      "nama_kategori": "Ilmu Komputer & Informatika",
      "deskripsi": "Pemrograman, jaringan, database, dan kecerdasan buatan",
      "created_at": "2026-12-01T05:01:18.000000Z",
      "updated_at": "2026-12-01T05:01:18.000000Z"
    },
    "publisher": {
      "id": 1,
      "nama_penerbit": "Penerbit Informatika",
      "kota": "Bandung",
      "no_telepon": "022-7564231",
      "created_at": "2026-12-01T05:01:18.000000Z",
      "updated_at": "2026-12-01T05:01:18.000000Z"
    }
  }
}
```

#### D. Endpoint terlindungi tanpa bearer token

**Request**

```http
GET /api/user HTTP/1.1
Host: 127.0.0.1:8000
Accept: application/json
```

**Response aktual — 401 Unauthorized**

```json
{
  "message": "Unauthenticated."
}
```

#### E. Buku dengan ID yang tidak tersedia

**Request**

```http
GET /api/books/999999 HTTP/1.1
Host: 127.0.0.1:8000
Accept: application/json
```

**Response aktual — 404 Not Found**

```text
{
  "message": "No query results for model [App\\Models\\Book] 999999",
  "exception": "Symfony\\Component\\HttpKernel\\Exception\\NotFoundHttpException",
  "file": "...\\Illuminate\\Foundation\\Exceptions\\Handler.php",
  "line": 773,
  "trace": [ ... ]
}
```

Path lengkap dan stack trace dipersingkat karena memuat lokasi file lokal.
Response tersebut menunjukkan bahwa mode debug aktif; jangan gunakan
`APP_DEBUG=true` di production.

Collection **pert13** di Postman kini memiliki folder Autentikasi, Buku,
Peminjaman, dan Skenario Negatif, request dengan deskripsi dan assertion, serta
environment **Pert13 Laravel Local**. Runner telah dibuka/diminta, tetapi belum
ada laporan hasil eksekusi script test yang bisa diverifikasi. Pemanggilan
request login melalui runner tidak berhasil karena `{{base_url}}` tidak
ter-resolve di konteks request aktif. Karena itu, hasil di atas hanya
mengesahkan request GET yang dicantumkan; login berhasil, endpoint terlindungi
dengan token, POST/PUT/DELETE, dan assertion Collection Runner **belum
dinyatakan lulus**.

Request POST peminjaman sukses sengaja tidak dijalankan: implementasi
menyimpan transaksi permanen dan mengurangi stok buku, serta tidak menyediakan
route pembatalan/penghapusan peminjaman. Dokumentasi Postman disimpan di
collection; belum dipublikasikan sebagai tautan publik.

## 7. Screenshot Routes/api.php
![SS API SPECIFICATION](image.png)

## 6. Hasil analisis source code

- Aplikasi memakai Laravel 13 dan PHP 8.3+, Eloquent, MySQL secara default,
  Sanctum untuk token API, serta migration dan seeder untuk data perpustakaan.
- **Kekurangan yang diperbaiki:** konfigurasi `config/database.php` tidak ada,
  padahal aplikasi memakai migration, seeder, dan koneksi database. File
  tersebut sekarang menyediakan MySQL (default `.env.example`), SQLite, dan
  konfigurasi dasar Redis.
- **Belum ada pengujian API otomatis:** file test yang tersedia hanya menguji
  halaman `/`. Pengujian endpoint pada bagian sebelumnya adalah prosedur
  manual, bukan hasil dari test suite.
- Catatan route buku menyebut peran Admin/Pustakawan, tetapi route saat ini
  hanya memeriksa `auth:sanctum`; pembatasan berdasarkan peran belum
  diterapkan.
- Endpoint daftar peminjaman mengembalikan semua data kepada setiap pengguna
  terautentikasi, dan pembuatan peminjaman menerima `user_id` dari request.
  Aturan kepemilikan/otorisasi perlu ditentukan sebelum akses ini dianggap
  sesuai kebutuhan aplikasi.
- Belum ditemukan Form Request. Validasi buku dan peminjaman dilakukan
  langsung di controller. Fitur `bahasa` pada daftar TODO juga belum ada pada
  migration, model, validasi, atau respons API.

Temuan tersebut didasarkan pada
[`routes/api.php`](after/PerpustakaanUnivPancasilaApp/routes/api.php),
controller API, model di
[`app/Models`](after/PerpustakaanUnivPancasilaApp/app/Models),
migration di
[`database/migrations`](after/PerpustakaanUnivPancasilaApp/database/migrations),
serta test di
[`tests/Feature/ExampleTest.php`](after/PerpustakaanUnivPancasilaApp/tests/Feature/ExampleTest.php).