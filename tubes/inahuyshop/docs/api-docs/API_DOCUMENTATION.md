# Dokumentasi API - InahuyShop (Inahuy Shop API)

Dokumentasi API untuk **Tugas Besar Praktikum PBO A** pada aplikasi layanan HTTP Request **InahuyShop** (_Ecommerce Product Digital_).

---

## 1. Konfigurasi Environment

Sebelum menjalankan pengujian API melalui Postman, pastikan environment **Inahuy Shop API** telah diimpor dan diaktifkan dengan variabel berikut:

| Variabel           | Nilai Default           | Keterangan                                                         |
| :----------------- | :---------------------- | :----------------------------------------------------------------- |
| `baseUrl`          | `http://localhost:8081` | URL utama untuk mengakses layanan Inahuy Shop API.                   |
| `prodEbook`        | `1`                     | ID contoh produk dengan tipe e-book (`PDF_READ`).                  |
| `prodTemplate`     | `5`                     | ID contoh produk dengan tipe template (`DOWNLOAD_ZIP`).            |
| `prodInactive`     | `7`                     | ID contoh produk berstatus tidak aktif (`INACTIVE`).               |
| `prodMissing`      | `999`                   | ID produk yang tidak tersedia di database (untuk pengujian error). |
| `createdProductId` | _(kosong)_              | Variabel dinamis untuk menyimpan ID produk yang baru dibuat.       |

---

## 2. Daftar Endpoint

### A. Mengambil Semua Data Produk (`all-products`)

Endpoint ini berfungsi untuk menampilkan seluruh daftar produk digital yang tersimpan pada sistem **InahuyShop** melalui layanan admin.

- **Method:** `GET`
- **URL:** `{{baseUrl}}/api/admin/products`
- **Full URL (Lokal):** `http://localhost:8081/api/admin/products`

#### Request Headers

| Key      | Value              | Keterangan                                             |
| :------- | :----------------- | :----------------------------------------------------- |
| `Accept` | `application/json` | Menentukan format respons yang diharapkan dari server. |
| `Host`   | `localhost:8081`   | Menentukan domain dan port tujuan server.              |

#### Contoh Respons Sukses (`200 OK`)

```json
[
  {
    "id": 1,
    "name": "Panduan Dasar OOP Java",
    "price": 75000,
    "category": "Pemrograman",
    "status": "ACTIVE",
    "deliveryType": "PDF_READ"
  },
  {
    "id": 2,
    "name": "Ringkasan Arsitektur MVC",
    "price": 60000,
    "category": "Pemrograman",
    "status": "ACTIVE",
    "deliveryType": "PDF_READ"
  },
  {
    "id": 3,
    "name": "Microservices with Java",
    "price": 120000,
    "category": "Pemrograman",
    "status": "ACTIVE",
    "deliveryType": "PDF_READ"
  },
  {
    "id": 4,
    "name": "Mahir Pemrograman PHP",
    "price": 43500,
    "category": "Pemrograman",
    "status": "ACTIVE",
    "deliveryType": "PDF_READ"
  },
  {
    "id": 5,
    "name": "Template Laporan Keuangan",
    "price": 45000,
    "category": "Bisnis",
    "status": "ACTIVE",
    "deliveryType": "DOWNLOAD_ZIP"
  },
  {
    "id": 6,
    "name": "Template Seminar Proposal",
    "price": 55000,
    "category": "Bisnis",
    "status": "ACTIVE",
    "deliveryType": "DOWNLOAD_ZIP"
  },
  {
    "id": 7,
    "name": "Template Proposal Usaha",
    "price": 55000,
    "category": "Bisnis",
    "status": "INACTIVE",
    "deliveryType": "DOWNLOAD_ZIP"
  },
  {
    "id": 8,
    "name": "Paket Ikon Minimalis",
    "price": 120000,
    "category": "Desain",
    "status": "ACTIVE",
    "deliveryType": "DOWNLOAD_ZIP"
  },
  {
    "id": 9,
    "name": "Paket Mockup Kemasan",
    "price": 150000,
    "category": "Desain",
    "status": "ACTIVE",
    "deliveryType": "DOWNLOAD_ZIP"
  }
]
```

#### Struktur Field Respons

| Field          | Tipe Data | Deskripsi                                                          |
| :------------- | :-------- | :----------------------------------------------------------------- |
| `id`           | `Integer` | Nomor identitas unik produk.                                       |
| `name`         | `String`  | Nama produk digital.                                               |
| `price`        | `Number`  | Harga produk dalam satuan Rupiah.                                  |
| `category`     | `String`  | Kategori produk (contoh: `Pemrograman`, `Bisnis`, `Desain`).       |
| `status`       | `String`  | Status ketersediaan produk (`ACTIVE` atau `INACTIVE`).             |
| `deliveryType` | `String`  | Metode pengiriman produk digital (`PDF_READ` atau `DOWNLOAD_ZIP`). |

---

## 3. Cara Menjalankan Pengujian di Postman

1. Impor file `Tubes_InahuyShop_Ecommerce_Product_Digital.postman_collection.json` ke dalam Postman.
2. Impor file `Admin_Service.postman_environment.json` dan pilih **Inahuy Shop API** pada menu dropdown environment di pojok kanan atas.
3. Pastikan server backend **Inahuy Shop API** sudah berjalan pada port `8081`.
4. Jalankan request `all-products` secara manual atau melalui **Collection Runner**.
