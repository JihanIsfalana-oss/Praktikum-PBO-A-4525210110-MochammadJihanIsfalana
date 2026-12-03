# **Dokumentasi API - InahuyShop (Inahuy Shop API)**

Dokumentasi API untuk **Tugas Besar Praktikum PBO A** pada aplikasi layanan HTTP Request **InahuyShop** (_Ecommerce Product Digital_).

---

## 1. Konfigurasi Environment

Sebelum menjalankan pengujian API melalui Postman, pastikan environment **Inahuy Shop API** telah diimpor dan diaktifkan dengan variabel berikut:

| Variabel           | Nilai Default           | Keterangan                                                                     |
| :----------------- | :---------------------- | :----------------------------------------------------------------------------- |
| `baseUrl`          | `http://localhost:8081` | URL utama untuk mengakses layanan Inahuy Shop API.                             |
| `baseUrlCust`      | `http://localhost:8082` | URL layanan customer dan katalog.                                              |
| `prodEbook`        | `1`                     | ID contoh produk dengan tipe e-book (`PDF_READ`).                              |
| `prodTemplate`     | `5`                     | ID contoh produk dengan tipe template (`DOWNLOAD_ZIP`).                        |
| `prodInactive`     | `7`                     | ID contoh produk berstatus tidak aktif (`INACTIVE`).                           |
| `prodMissing`      | `999`                   | ID produk yang tidak tersedia di database (untuk pengujian error).             |
| `createdProductId` | _(kosong)_              | Variabel dinamis untuk menyimpan ID produk yang baru dibuat.                   |
| `customerId`       | `1`                     | Pelanggan seed untuk pengujian cart dan order; jangan aktifkan membership-nya. |
| `newCustomerId`    | _(kosong)_              | Diisi oleh tes `create-customer`.                                              |
| `newCustomerEmail` | _(kosong)_              | Diisi dari respons `create-customer` untuk pengujian email duplikat.           |
| `orderId`          | `1`                     | Diisi oleh tes `checkout-with-voucher`.                                        |
| `planId`           | `1`                     | ID paket membership seed untuk pelanggan uji yang baru dibuat.                 |
| `voucherUsedCount` | _(kosong)_              | Diisi sebelum penebusan UJI20 untuk memeriksa kenaikan kuota terpakai.         |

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

### B. Pengujian Endpoint Produk Admin (`product-requests`)

Endpoint berikut melengkapi `GET /api/admin/products` yang dijelaskan pada bagian A.

| Request                                       | Method   | URL                                                   | Payload                                                                                    | Hasil yang diperiksa                                                                               |
| :-------------------------------------------- | :------- | :---------------------------------------------------- | :----------------------------------------------------------------------------------------- | :------------------------------------------------------------------------------------------------- |
| `create-product`                              | `POST`   | `{{baseUrl}}/api/admin/products`                      | `{"type":"EBOOK","name":"Runner Test Product","price":30000,"category":"Testing"}`         | `201 Created`; ID respons disimpan ke `createdProductId`.                                          |
| `edit-product`                                | `PUT`    | `{{baseUrl}}/api/admin/products/{{createdProductId}}` | `{"type":"EBOOK","name":"Runner Test Product Revised","price":35000,"category":"Testing"}` | `200 OK`.                                                                                          |
| `get-created-product`                         | `GET`    | `{{baseUrl}}/api/admin/products/{{createdProductId}}` | -                                                                                          | `200 OK`.                                                                                          |
| `communication-per-services-all-products`     | `GET`    | `{{baseUrl}}/api/internal/products`                   | -                                                                                          | `200 OK`; endpoint internal.                                                                       |
| `communication-per-services-specific-product` | `GET`    | `{{baseUrl}}/api/internal/products/{{prodEbook}}`     | -                                                                                          | `200 OK`; endpoint internal.                                                                       |
| `get-product-not-found`                       | `GET`    | `{{baseUrl}}/api/admin/products/{{prodMissing}}`      | -                                                                                          | `404 Not Found`.                                                                                   |
| `create-product-invalid-type`                 | `POST`   | `{{baseUrl}}/api/admin/products`                      | `{"type":"BUKU_FISIK","name":"Tidak Valid","price":30000,"category":"Umum"}`               | `400 Bad Request`.                                                                                 |
| `delete-product`                              | `DELETE` | `{{baseUrl}}/api/admin/products/{{createdProductId}}` | -                                                                                          | `200 OK`; respons harus memiliki `status: "INACTIVE"` karena operasi ini adalah penghapusan lunak. |

### C. Pengujian Membership (`membership-requests`)

| Request                                          | Method | URL                                                    | Payload                                                                                            | Hasil yang diperiksa         |
| :----------------------------------------------- | :----- | :----------------------------------------------------- | :------------------------------------------------------------------------------------------------- | :--------------------------- |
| `all-memberships-available`                      | `GET`  | `{{baseUrl}}/api/admin/membership-plans`               | -                                                                                                  | `200 OK`.                    |
| `add-membership-plans`                           | `POST` | `{{baseUrl}}/api/admin/membership-plans`               | `{"name":"Runner Membership {{$timestamp}}","price":30000,"durationDays":30,"discountPercent":10}` | `201 Created`.               |
| `communication-per-services-specific-membership` | `GET`  | `{{baseUrl}}/api/internal/membership-plans/{{planId}}` | -                                                                                                  | `200 OK`; endpoint internal. |

Request aktivasi membership pelanggan diuji pada bagian E. Gunakan `newCustomerId`, bukan `customerId` seed.

### D. Pengujian Voucher (`voucher-requests`)

| Request                                       | Method | URL                                              | Payload                                                                                                | Hasil yang diperiksa                                              |
| :-------------------------------------------- | :----- | :----------------------------------------------- | :----------------------------------------------------------------------------------------------------- | :---------------------------------------------------------------- |
| `all-vouchers-available`                      | `GET`  | `{{baseUrl}}/api/admin/vouchers`                 | -                                                                                                      | `200 OK`.                                                         |
| `add-vouchers`                                | `POST` | `{{baseUrl}}/api/admin/vouchers`                 | `{"code":"UJI20","type":"PERCENT","discountValue":20,"validUntil":"2030-12-31T23:59:59Z","quota":100}` | `201 Created`; membuat voucher uji `UJI20`.                       |
| `communication-per-services-specific-voucher` | `GET`  | `{{baseUrl}}/api/internal/vouchers/UJI20`        | -                                                                                                      | `200 OK`; `usedCount` awal disimpan ke `voucherUsedCount`.        |
| `communication-per-services-redeem-voucher`   | `POST` | `{{baseUrl}}/api/internal/vouchers/UJI20/redeem` | -                                                                                                      | `200 OK`; `usedCount` harus bertambah satu dari nilai sebelumnya. |
| `voucher-expired`                             | `GET`  | `{{baseUrl}}/api/internal/vouchers/KEDALUWARSA`  | -                                                                                                      | `422 Unprocessable Entity`.                                       |

Voucher `UJI20` tidak tersedia pada data seed. Jalankan `add-vouchers` hanya jika kode tersebut belum ada; voucher `DISKON10` tetap digunakan untuk checkout.

### E. Pendaftaran dan Profil Pelanggan (`customer-requests`)

| Request                           | Method | URL                                                          | Payload                                                                           | Hasil yang diperiksa                                                                    |
| :-------------------------------- | :----- | :----------------------------------------------------------- | :-------------------------------------------------------------------------------- | :-------------------------------------------------------------------------------------- |
| `create-customer`                 | `POST` | `{{baseUrlCust}}/api/customers`                              | `{"name":"Pelanggan Uji","email":"uji-{{$timestamp}}@contoh.test"}`               | `201 Created`; ID dan email respons disimpan ke `newCustomerId` dan `newCustomerEmail`. |
| `create-customer-duplicate-email` | `POST` | `{{baseUrlCust}}/api/customers`                              | `{"name":"Budi Lagi","email":"{{newCustomerEmail}}"}`                             | `409 Conflict`; email menggunakan hasil request pendaftaran sebelumnya.                 |
| `create-customer-invalid`         | `POST` | `{{baseUrlCust}}/api/customers`                              | `{"name":"","email":"bukan-email"}`                                               | `400 Bad Request`.                                                                      |
| `get-customer`                    | `GET`  | `{{baseUrlCust}}/api/customers/{{customerId}}`               | -                                                                                 | `200 OK`.                                                                               |
| `update-customer`                 | `PUT`  | `{{baseUrlCust}}/api/customers/{{newCustomerId}}`            | `{"name":"Pelanggan Uji Revisi","email":"uji-revisi-{{$timestamp}}@contoh.test"}` | `200 OK`.                                                                               |
| `activate-membership`             | `POST` | `{{baseUrlCust}}/api/customers/{{newCustomerId}}/membership` | `{"planId":{{planId}}}`                                                           | `200 OK`; aktivasi hanya untuk pelanggan baru.                                          |
| `get-customer-not-found`          | `GET`  | `{{baseUrlCust}}/api/customers/999`                          | -                                                                                 | `404 Not Found`.                                                                        |

Jangan mengaktifkan membership untuk `{{customerId}}` (pelanggan seed 1), karena pelanggan tersebut dipakai dalam skenario checkout dengan voucher.

### F. Katalog Produk (`catalog-requests`)

#### Mengambil Produk yang Tersedia (`all-products-in-catalog`)

- **Method:** `GET`
- **URL:** `{{baseUrlCust}}/api/catalog/products`
- **Hasil yang diperiksa:** `200 OK`; skrip tes memastikan ID `{{prodInactive}}` tidak muncul dalam daftar katalog.

### G. Cart Pelanggan (`cart-requests`)

| Request                          | Method | URL                                                       | Payload                          | Hasil yang diperiksa |
| :------------------------------- | :----- | :-------------------------------------------------------- | :------------------------------- | :------------------- |
| `add-ebook-to-cart`              | `POST` | `{{baseUrlCust}}/api/customers/{{customerId}}/cart/items` | `{"productId":{{prodEbook}}}`    | `201 Created`.       |
| `get-cart`                       | `GET`  | `{{baseUrlCust}}/api/customers/{{customerId}}/cart`       | -                                | `200 OK`.            |
| `add-template-to-cart`           | `POST` | `{{baseUrlCust}}/api/customers/{{customerId}}/cart/items` | `{"productId":{{prodTemplate}}}` | `201 Created`.       |
| `add-inactive-to-cart`           | `POST` | `{{baseUrlCust}}/api/customers/{{customerId}}/cart/items` | `{"productId":{{prodInactive}}}` | `409 Conflict`.      |
| `add-missing-to-cart`            | `POST` | `{{baseUrlCust}}/api/customers/{{customerId}}/cart/items` | `{"productId":{{prodMissing}}}`  | `404 Not Found`.     |
| `add-to-cart-customer-not-found` | `POST` | `{{baseUrlCust}}/api/customers/999/cart/items`            | `{"productId":{{prodEbook}}}`    | `404 Not Found`.     |

### H. Checkout dan Pembayaran (`order-requests`)

Semua request pada bagian ini menggunakan `{{customerId}}` yang bernilai `1`.

| Request                 | Method | URL                                                                   | Payload                      | Hasil yang diperiksa                                                   |
| :---------------------- | :----- | :-------------------------------------------------------------------- | :--------------------------- | :--------------------------------------------------------------------- |
| `checkout-with-voucher` | `POST` | `{{baseUrlCust}}/api/customers/{{customerId}}/orders`                 | `{"voucherCode":"DISKON10"}` | `201 Created`; ID respons disimpan ke `orderId`.                       |
| `checkout-empty-cart`   | `POST` | `{{baseUrlCust}}/api/customers/{{customerId}}/orders`                 | -                            | `409 Conflict`; dijalankan setelah checkout pertama mengosongkan cart. |
| `pay-unknown-method`    | `POST` | `{{baseUrlCust}}/api/customers/{{customerId}}/orders/{{orderId}}/pay` | `{"method":"CRYPTO"}`        | `400 Bad Request`.                                                     |
| `pay-order`             | `POST` | `{{baseUrlCust}}/api/customers/{{customerId}}/orders/{{orderId}}/pay` | `{"method":"EWALLET"}`       | `200 OK`; status pesanan harus `PAID`.                                 |
| `pay-order-again`       | `POST` | `{{baseUrlCust}}/api/customers/{{customerId}}/orders/{{orderId}}/pay` | `{"method":"EWALLET"}`       | `409 Conflict`.                                                        |
| `list-customer-orders`  | `GET`  | `{{baseUrlCust}}/api/customers/{{customerId}}/orders`                 | -                            | `200 OK`.                                                              |
| `get-order-detail`      | `GET`  | `{{baseUrlCust}}/api/customers/{{customerId}}/orders/{{orderId}}`     | -                            | `200 OK`.                                                              |

### I. Monitoring Pesanan Admin (`monitoring-requests`)

| Request                   | Method  | URL                                               | Payload                  | Hasil yang diperiksa                            |
| :------------------------ | :------ | :------------------------------------------------ | :----------------------- | :---------------------------------------------- |
| `monitoring-summary`      | `GET`   | `{{baseUrl}}/api/admin/monitoring/summary`        | -                        | `200 OK`.                                       |
| `list-orders`             | `GET`   | `{{baseUrl}}/api/admin/orders`                    | -                        | `200 OK`.                                       |
| `change-order-status`     | `PATCH` | `{{baseUrl}}/api/admin/orders/{{orderId}}/status` | `{"status":"CANCELLED"}` | `409 Conflict` untuk pesanan yang sudah `PAID`. |
| `change-status-invalid`   | `PATCH` | `{{baseUrl}}/api/admin/orders/{{orderId}}/status` | `{"status":"BAHAYA"}`    | `400 Bad Request`.                              |
| `change-status-not-found` | `PATCH` | `{{baseUrl}}/api/admin/orders/9999/status`        | `{"status":"CANCELLED"}` | `404 Not Found`.                                |

Request pada folder ini adalah endpoint operator `/api/admin/*`, bukan komunikasi antarservis.

### J. Komunikasi Internal Order (`communication-order-requests`)

Folder ini berisi endpoint `/api/internal/*` yang dipanggil `admin-service`, bukan endpoint operator.

| Request                   | Method | URL                                                      | Payload                  | Hasil yang diperiksa                                                    |
| :------------------------ | :----- | :------------------------------------------------------- | :----------------------- | :---------------------------------------------------------------------- |
| `internal-orders-summary` | `GET`  | `{{baseUrlCust}}/api/internal/orders/summary`            | -                        | `200 OK`.                                                               |
| `internal-orders-list`    | `GET`  | `{{baseUrlCust}}/api/internal/orders`                    | -                        | `200 OK`.                                                               |
| `internal-change-status`  | `PUT`  | `{{baseUrlCust}}/api/internal/orders/{{orderId}}/status` | `{"status":"CANCELLED"}` | `409 Conflict` setelah pembayaran; endpoint internal menggunakan `PUT`. |

### K. Membaca Ebook (`reading-requests`)

Semua request menggunakan pelanggan seed `3`, yaitu pelanggan yang belum membeli produk.

| Request               | Method | URL                                                                | Hasil yang diperiksa |
| :-------------------- | :----- | :----------------------------------------------------------------- | :------------------- |
| `read-ebook-page-1`   | `GET`  | `{{baseUrlCust}}/api/customers/3/reading/{{prodEbook}}/pages/1`    | `200 OK`.            |
| `read-non-ebook`      | `GET`  | `{{baseUrlCust}}/api/customers/3/reading/{{prodTemplate}}/pages/1` | `400 Bad Request`.   |
| `read-page-not-found` | `GET`  | `{{baseUrlCust}}/api/customers/3/reading/{{prodEbook}}/pages/99`   | `400 Bad Request`.   |

---

## 3. Cara Menjalankan Pengujian di Postman

1. Impor file `Tubes_InahuyShop_Ecommerce_Product_Digital.postman_collection.json` ke dalam Postman.
2. Impor file `Inahuy Shop API.postman_environment.json` dan pilih **Inahuy Shop API** pada menu dropdown environment di pojok kanan atas.
3. Pastikan `admin-service` berjalan pada port `8081` dan `customer-service` pada port `8082`.
4. Untuk mencoba API manual, jalankan request `all-products`. Untuk menguji skenario koleksi, jalankan folder satu per satu sesuai urutan pada Bagian 4.

## 4. Urutan Collection Runner

Jalankan folder satu per satu dengan urutan berikut agar data yang dibuat oleh request sebelumnya tersedia:

1. `admin-api-testing / product-requests`
2. `admin-api-testing / membership-requests`, lalu `admin-api-testing / voucher-requests`
3. `customer-api-testing / customer-requests`
4. `customer-api-testing / catalog-requests`
5. `customer-api-testing / cart-requests`
6. `customer-api-testing / order-requests`
7. `admin-api-testing / monitoring-requests`
8. `customer-api-testing / communication-order-requests`
9. `customer-api-testing / reading-requests`

Di dalam `order-requests`, jalankan `checkout-with-voucher` sebelum `checkout-empty-cart`; checkout pertama mengosongkan cart. Pembayaran harus dilakukan sebelum tes perubahan status pesanan yang mengharapkan `409`.

Request `add-vouchers` membuat voucher `UJI20` karena voucher tersebut tidak termasuk data seed. Jalankan request itu hanya jika `UJI20` belum ada di database. Request `create-customer` menyimpan email hasil pendaftaran agar `create-customer-duplicate-email` menguji duplikasi terhadap seed aktual, tanpa mengasumsikan email tertentu. Folder `communication-order-requests` berisi endpoint internal yang dipanggil `admin-service`, bukan endpoint operator; prefix `communication-per-services-` hanya dipakai untuk rute `/api/internal/*`.
