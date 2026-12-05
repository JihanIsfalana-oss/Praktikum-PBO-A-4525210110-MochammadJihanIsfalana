# **TUGAS BESAR PRAKTIKUM PBO A - INAHUYSHOP E-COMMERCE PRODUK DIGITAL**

## I. Penjelasan Project

### I.I. Domain / Studi Kasus

InahuyShop adalah aplikasi backend untuk toko produk digital. Aplikasi menyediakan API untuk pelanggan yang ingin melihat katalog, mengelola keranjang, membuat pesanan, melakukan pembayaran, menggunakan voucher, mengaktifkan membership, dan membaca e-book. Admin dapat mengelola produk, voucher, paket membership, dan memantau pesanan Customer.

### I.II. Tech Stack

- Java 25
- Spring Boot 4.2.0
- Apache Maven 4.0.0-rc-7
- MySQL
- Spring Data JPA
- Flyway
- Postman
- Spring MVC

Aplikasi berupa backend API yang mengirimkan response JSON dan tidak memiliki antarmuka web.

### I.III. Arsitektur

Project ini menerapkan dua konsep arsitektur yaitu MVC (tanpa View/Frontend) dan Semi-Microservices menggunakan dua layanan Spring Boot:

- **Admin Service** menangani pengelolaan produk, voucher, paket membership, dan monitoring pesanan.
- **Customer Service** menangani pelanggan, katalog, keranjang, pesanan, pembayaran, dan pembacaan e-book.

Masing-masing service memiliki lapisan adapter web, application, domain, serta adapter persistence. Service mengakses database melalui repository dan dependency injection constructor. Customer Service juga berkomunikasi dengan Admin Service untuk mengambil data produk, voucher, dan paket membership.

### I.IV. Struktur Folder

```text
inahuyshop/
├── .mvn/
├── admin-service/
│   └── src/
│       ├── main/java/shop/inahuy/admin/
│       ├── main/resources/db/migration/
│       └── test/java/shop/inahuy/admin/
├── customer-service/
│   └── src/
│       ├── main/java/shop/inahuy/customer/
│       ├── main/resources/db/migration/
│       └── test/java/shop/inahuy/customer/
├── db/
│   └── create-databases.sql
├── docs/
│   ├── api-docs/
│   │   └── API_DOCUMENTATION.md
│   ├── diagrams/
│   │   ├── class-diagram-admin.puml
│   │   └── class-diagram-customer.puml
│   │   └── erd-admin.puml
│   │   └── erd-customer.puml
│   └── postman/
│       ├── Inahuy Shop API.postman_environment.json
│       └── Tubes_InahuyShop_Ecommerce_Product_Digital.postman_collection.json
├── images/
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## II. Instalasi

### II.I. Requirements

- Git & Github
- Java 25
- MySQL/MariaDB | 10.4.28-MariaDB (XAMPP)
- Apache Maven 4.0.0-rc-7
- Postman Web
- Postman Extensions VSCode

### II.II. Setup Project

#### II.II.I. Clone Repository

Clone repository kelompok dan masuk ke direktori project.

```bash
git clone https://github.com/JihanIsfalana-oss/Praktikum-PBO-A-4525210110-MochammadJihanIsfalana.git
cd Praktikum-PBO-A-4525210110-MochammadJihanIsfalana/tubes/inahuyshop
```

#### II.II.II. MySQL Setup

Buat database yang digunakan oleh kedua service:

```bash
mysql -u root < db/create-databases.sql
```

Buat Konfigurasi Hak Akses ke Database **MySQL** sesuai ketentuan di lokal, agar tiap service tidak bisa mengakses database yang bukan database khusus miliknya. Jalankan perintah berikut (pastikan xampp untuk MySQL **running**):

```bash
mysql -u root
```

lalu, pada terminal MySQL/MariaDB, jalankan Query berikut:

```sql
CREATE USER 'admin_service'@'localhost' IDENTIFIED BY 'password_admin';

CREATE USER 'admin_service'@'127.0.0.1' IDENTIFIED BY 'password_admin';

CREATE USER 'customer_service'@'localhost' IDENTIFIED BY 'password_customer';

CREATE USER 'customer_service'@'127.0.0.1' IDENTIFIED BY 'password_customer';

GRANT ALL PRIVILEGES ON admin_db.* TO 'admin_service'@'localhost';

GRANT ALL PRIVILEGES ON admin_db.* TO 'admin_service'@'127.0.0.1';

GRANT ALL PRIVILEGES ON customer_db.* TO 'customer_service'@'localhost';

GRANT ALL PRIVILEGES ON customer_db.* TO 'customer_service'@'127.0.0.1';

FLUSH PRIVILEGES;

EXIT;
```

Pastikan MySQL memiliki user yang dapat mengakses database `admin_db` dan `customer_db`. Konfigurasi default memakai user `admin_service` untuk Admin Service dan `customer_service` untuk Customer Service:

```bash
export ADMIN_DB_USER=admin_service
export ADMIN_DB_PASSWORD=password_admin
export CUSTOMER_DB_USER=customer_service
export CUSTOMER_DB_PASSWORD=password_customer
```

Pastikan terminal anda telah memiliki kredensialnya untuk hak akses **service** ke **database** yang sesuai dengan menjalankan perintah berikut:

```bash
echo $ADMIN_DB_USER
echo $ADMIN_DB_PASSWORD
echo $CUSTOMER_DB_USER
echo $CUSTOMER_DB_USER
```

`Pastikan sesuai dengan konfigurasi di MySQL nya.`

Flyway akan membuat tabel dan mengisi data awal saat masing-masing service dijalankan.

#### II.II.III. Server Admin Setup

Buka terminal pertama di direktori `tubes/inahuyshop`, lalu jalankan:

```bash
./mvnw -pl admin-service spring-boot:run
```

atau jika anda ingin menjalankannya di working directory **admin-service** secara langsung.

```bash
mvn spring-boot:run
```

Admin Service berjalan pada:

```text
http://localhost:8081
```

#### II.II.IV. Server Customer Setup

Buka terminal kedua di direktori `tubes/inahuyshop`, lalu jalankan:

```bash
./mvnw -pl customer-service spring-boot:run
```

atau jika anda ingin menjalankannya di working directory **customer-service** secara langsung.

```bash
mvn spring-boot:run
```

Customer Service berjalan pada:

```bash
http://localhost:8082
```

Untuk membersihkan direktori `target/` dan menjalankan unit test kedua service:

```bash
./mvnw clean test
```

atau jalankan di masing-masing service **(pastikan anda sedang berada di working directory tubes/inahuyshop/)**.

```bash
cd admin-service
mvn clean test
```

```bash
cd customer-service
mvn clean test
```

## III. Alur Penggunaan

1. Jalankan MySQL, Admin Service, dan Customer Service.
2. Lihat daftar produk aktif melalui `GET http://localhost:8082/api/catalog/products`.
3. Daftarkan pelanggan melalui `POST http://localhost:8082/api/customers`, atau gunakan data pelanggan seed untuk pengujian.
4. Tambahkan produk ke keranjang melalui `POST http://localhost:8082/api/customers/{customerId}/cart/items`.
5. Periksa isi keranjang melalui `GET http://localhost:8082/api/customers/{customerId}/cart`.
6. Buat pesanan melalui `POST http://localhost:8082/api/customers/{customerId}/orders`. Kode voucher dapat dikirim secara opsional.
7. Bayar pesanan melalui `POST http://localhost:8082/api/customers/{customerId}/orders/{orderId}/pay`.
8. Lihat daftar pesanan melalui `GET http://localhost:8082/api/customers/{customerId}/orders`.
9. Admin dapat mengelola produk, voucher, dan paket membership melalui endpoint Admin Service.
10. Untuk menjalankan skenario API, impor collection dan environment Postman dari folder `docs/postman/`, lalu ikuti urutan pengujian pada dokumentasi API.

## IV. Endpoint

URL di bawah memakai host dan port lokal default. Ganti nilai ID atau kode dengan data yang sesuai saat menguji. Contoh JSON merupakan contoh representatif. ID dan nilai tertentu dapat berubah sesuai isi database.

| Method | URL                                                           | Deskripsi                                                                                                                     | Hasil                                                                                                                                                                                                                                                                 |
| ------ | ------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| GET    | `http://localhost:8081/api/admin/products`                    | Menampilkan semua produk untuk admin                                                                                          | `200 OK`<br>`[{"id":1,"name":"Panduan Dasar OOP Java","price":75000.00,"category":"Pemrograman","status":"ACTIVE","deliveryType":"PDF_READ"}]`                                                                                                                        |
| GET    | `http://localhost:8081/api/admin/products/1`                  | Mengambil detail produk                                                                                                       | `200 OK`<br>`{"id":1,"name":"Panduan Dasar OOP Java","price":75000.00,"category":"Pemrograman","status":"ACTIVE","deliveryType":"PDF_READ"}`                                                                                                                          |
| POST   | `http://localhost:8081/api/admin/products`                    | Membuat produk. Body: `{"type":"EBOOK","name":"Ebook Contoh","price":30000,"category":"Pemrograman"}`                         | `201 Created`<br>`{"id":10,"name":"Ebook Contoh","price":30000.00,"category":"Pemrograman","status":"ACTIVE","deliveryType":"PDF_READ"}`                                                                                                                              |
| PUT    | `http://localhost:8081/api/admin/products/10`                 | Memperbarui produk. Body: `{"type":"EBOOK","name":"Ebook Revisi","price":35000,"category":"Pemrograman"}`                     | `200 OK`<br>`{"id":10,"name":"Ebook Revisi","price":35000.00,"category":"Pemrograman","status":"ACTIVE","deliveryType":"PDF_READ"}`                                                                                                                                   |
| DELETE | `http://localhost:8081/api/admin/products/1`                  | Menonaktifkan produk secara lunak                                                                                             | `200 OK`<br>`{"id":1,"name":"Panduan Dasar OOP Java","price":75000.00,"category":"Pemrograman","status":"INACTIVE","deliveryType":"PDF_READ"}`                                                                                                                        |
| GET    | `http://localhost:8081/api/internal/products`                 | Mengambil daftar produk untuk komunikasi antarservice                                                                         | `200 OK`<br>`[{"id":1,"name":"Panduan Dasar OOP Java","price":75000.00,"category":"Pemrograman","status":"ACTIVE","deliveryType":"PDF_READ"}]`                                                                                                                        |
| GET    | `http://localhost:8081/api/internal/products/1`               | Mengambil detail produk untuk komunikasi antarservice                                                                         | `200 OK`<br>`{"id":1,"name":"Panduan Dasar OOP Java","price":75000.00,"category":"Pemrograman","status":"ACTIVE","deliveryType":"PDF_READ"}`                                                                                                                          |
| GET    | `http://localhost:8081/api/admin/membership-plans`            | Menampilkan semua paket membership                                                                                            | `200 OK`<br>`[{"id":1,"name":"Membership Bulanan","price":50000.00,"durationDays":30,"discountPercent":15}]`                                                                                                                                                          |
| POST   | `http://localhost:8081/api/admin/membership-plans`            | Membuat paket membership. Body: `{"name":"Membership Contoh","price":30000,"durationDays":30,"discountPercent":10}`           | `201 Created`<br>`{"id":3,"name":"Membership Contoh","price":30000.00,"durationDays":30,"discountPercent":10}`                                                                                                                                                        |
| GET    | `http://localhost:8081/api/internal/membership-plans/1`       | Mengambil paket membership untuk komunikasi antarservice                                                                      | `200 OK`<br>`{"id":1,"name":"Membership Bulanan","price":50000.00,"durationDays":30,"discountPercent":15}`                                                                                                                                                            |
| GET    | `http://localhost:8081/api/admin/vouchers`                    | Menampilkan semua voucher                                                                                                     | `200 OK`<br>`[{"code":"DISKON10","type":"PERCENT","discountValue":10.00,"validUntil":"2030-12-31T23:59:59Z","quota":100,"usedCount":0}]`                                                                                                                              |
| POST   | `http://localhost:8081/api/admin/vouchers`                    | Membuat voucher. Body: `{"code":"UJI20","type":"PERCENT","discountValue":20,"validUntil":"2030-12-31T23:59:59Z","quota":100}` | `201 Created`<br>`{"code":"UJI20","type":"PERCENT","discountValue":20.00,"validUntil":"2030-12-31T23:59:59Z","quota":100,"usedCount":0}`                                                                                                                              |
| GET    | `http://localhost:8081/api/internal/vouchers/DISKON10`        | Memvalidasi voucher untuk komunikasi antarservice                                                                             | `200 OK`<br>`{"code":"DISKON10","type":"PERCENT","discountValue":10.00,"validUntil":"2030-12-31T23:59:59Z","quota":100,"usedCount":0}`                                                                                                                                |
| POST   | `http://localhost:8081/api/internal/vouchers/DISKON10/redeem` | Menebus voucher untuk komunikasi antarservice                                                                                 | `200 OK`<br>`{"code":"DISKON10","type":"PERCENT","discountValue":10.00,"validUntil":"2030-12-31T23:59:59Z","quota":100,"usedCount":1}`                                                                                                                                |
| GET    | `http://localhost:8081/api/admin/monitoring/summary`          | Menampilkan ringkasan pesanan, pendapatan, dan membership                                                                     | `200 OK`<br>`{"ordersByStatus":{"PAID":1},"paidRevenue":67500.00,"activeMembers":1}`                                                                                                                                                                                  |
| GET    | `http://localhost:8081/api/admin/orders`                      | Menampilkan daftar ringkas pesanan untuk admin                                                                                | `200 OK`<br>`[{"id":1,"customerId":1,"status":"PAID","total":67500.00}]`                                                                                                                                                                                              |
| PATCH  | `http://localhost:8081/api/admin/orders/1/status`             | Mengubah status pesanan. Body: `{"status":"CANCELLED"}`                                                                       | `200 OK`<br>`{"id":1,"customerId":1,"status":"CANCELLED","total":67500.00}`                                                                                                                                                                                           |
| POST   | `http://localhost:8082/api/customers`                         | Mendaftarkan pelanggan. Body: `{"name":"Pelanggan Uji","email":"uji@example.test"}`                                           | `201 Created`<br>`{"id":4,"name":"Pelanggan Uji","email":"uji@example.test","membershipValidUntil":null}`                                                                                                                                                             |
| GET    | `http://localhost:8082/api/customers/1`                       | Mengambil profil pelanggan                                                                                                    | `200 OK`<br>`{"id":1,"name":"Mochammad Jihan Isfalana","email":"wallbreker22@gmail.com","membershipValidUntil":null}`                                                                                                                                                 |
| PUT    | `http://localhost:8082/api/customers/1`                       | Memperbarui profil pelanggan. Body: `{"name":"Pelanggan Revisi","email":"revisi@example.test"}`                               | `200 OK`<br>`{"id":1,"name":"Pelanggan Revisi","email":"revisi@example.test","membershipValidUntil":null}`                                                                                                                                                            |
| POST   | `http://localhost:8082/api/customers/1/membership`            | Mengaktifkan membership. Body: `{"planId":1}`                                                                                 | `200 OK`<br>`{"id":1,"name":"Pelanggan Uji","email":"uji@example.test","membershipValidUntil":"2030-12-31T23:59:59Z"}`                                                                                                                                                |
| GET    | `http://localhost:8082/api/catalog/products`                  | Menampilkan produk aktif yang dapat dibeli                                                                                    | `200 OK`<br>`[{"id":1,"name":"Panduan Dasar OOP Java","price":75000.00,"status":"ACTIVE","deliveryType":"PDF_READ"}]`                                                                                                                                                 |
| GET    | `http://localhost:8082/api/customers/1/cart`                  | Menampilkan keranjang pelanggan                                                                                               | `200 OK`<br>`{"customerId":1,"items":[],"subtotal":0.00}`                                                                                                                                                                                                             |
| POST   | `http://localhost:8082/api/customers/1/cart/items`            | Menambahkan produk ke keranjang. Body: `{"productId":1}`                                                                      | `201 Created`<br>`{"customerId":1,"items":[{"productId":1,"name":"Panduan Dasar OOP Java","unitPrice":75000.00,"deliveryType":"PDF_READ"}],"subtotal":75000.00}`                                                                                                      |
| POST   | `http://localhost:8082/api/customers/1/orders`                | Membuat pesanan. Body opsional: `{"voucherCode":"DISKON10"}`                                                                  | `201 Created`<br>`{"id":1,"customerId":1,"status":"PENDING_PAYMENT","voucherCode":"DISKON10","subtotal":75000.00,"discountAmount":7500.00,"total":67500.00,"items":[{"productId":1,"name":"Panduan Dasar OOP Java","unitPrice":75000.00,"deliveryType":"PDF_READ"}]}` |
| GET    | `http://localhost:8082/api/customers/1/orders`                | Menampilkan daftar pesanan pelanggan                                                                                          | `200 OK`<br>`[{"id":1,"customerId":1,"status":"PENDING_PAYMENT","voucherCode":"DISKON10","subtotal":75000.00,"discountAmount":7500.00,"total":67500.00,"items":[{"productId":1,"name":"Panduan Dasar OOP Java","unitPrice":75000.00,"deliveryType":"PDF_READ"}]}]`    |
| GET    | `http://localhost:8082/api/customers/1/orders/1`              | Mengambil detail pesanan pelanggan                                                                                            | `200 OK`<br>`{"id":1,"customerId":1,"status":"PENDING_PAYMENT","voucherCode":"DISKON10","subtotal":75000.00,"discountAmount":7500.00,"total":67500.00,"items":[{"productId":1,"name":"Panduan Dasar OOP Java","unitPrice":75000.00,"deliveryType":"PDF_READ"}]}`      |
| POST   | `http://localhost:8082/api/customers/1/orders/1/pay`          | Membayar pesanan. Body: `{"method":"EWALLET"}`                                                                                | `200 OK`<br>`{"id":1,"customerId":1,"status":"PAID","voucherCode":"DISKON10","subtotal":75000.00,"discountAmount":7500.00,"total":67500.00,"items":[{"productId":1,"name":"Panduan Dasar OOP Java","unitPrice":75000.00,"deliveryType":"PDF_READ"}]}`                 |
| GET    | `http://localhost:8082/api/customers/3/reading/1/pages/1`     | Membaca halaman pertama e-book                                                                                                | `200 OK`<br>`{"productId":1,"pageNumber":1,"content":"Halaman 1: Pemrograman berorientasi objek memandang program sebagai kumpulan objek yang saling berinteraksi."}`                                                                                                 |
| GET    | `http://localhost:8082/api/internal/orders/summary`           | Menampilkan ringkasan pesanan untuk komunikasi antarservice                                                                   | `200 OK`<br>`{"ordersByStatus":{"PAID":1},"paidRevenue":67500.00,"activeMembers":1}`                                                                                                                                                                                  |
| GET    | `http://localhost:8082/api/internal/orders`                   | Menampilkan daftar ringkas pesanan untuk komunikasi antarservice                                                              | `200 OK`<br>`[{"id":1,"customerId":1,"status":"PAID","total":67500.00}]`                                                                                                                                                                                              |
| PUT    | `http://localhost:8082/api/internal/orders/1/status`          | Mengubah status pesanan melalui komunikasi antarservice. Body: `{"status":"CANCELLED"}`                                       | `200 OK`<br>`{"id":1,"customerId":1,"status":"CANCELLED","total":67500.00}`                                                                                                                                                                                           |

## V. Entity Relationship Diagram (ERD)

Sumber diagram Draw.io yang tersedia:

- [ERD Admin Service](./docs/diagrams/erd-admin.drawio)

![ERD Admin](./images/erd-admin.png)

---

- [ERD Customer Service](./docs/diagrams/erd-customer.drawio)

![ERD Customer](./images/erd-customer.png)

## VI. Class Diagram

Sumber diagram PlantUML yang tersedia:

- [Class Diagram Admin Service](docs/diagrams/class-diagram-admin.puml)

## ![Class Diagram Admin 1](./images/admin-class-diagram-1.png)

![Class Diagram Admin 1](./images/admin-class-diagram-2.png)

---

- [Class Diagram Customer Service](docs/diagrams/class-diagram-customer.puml)

## ![Class Diagram Admin 1](./images/customer-class-diagram-1.png)

## ![Class Diagram Admin 1](./images/customer-class-diagram-2.png)

![Class Diagram Admin 1](./images/customer-class-diagram-3.png)

## VII. Tim Pengembang

| Nama                     | NPM        | Kontribusi                                                                                                  |
| ------------------------ | ---------- | ----------------------------------------------------------------------------------------------------------- |
| Mochammad Jihan Isfalana | 4525210110 | Conceptor, admin-service, Testing API, API Specificator, Documentor API, Quality Assurance, Document Report |
| Muhammad Rafif Akbar     | 4525210125 | customer-service, Class Diagram, Entity Relationship Diagram, Database, PowerPoint Slide Deck               |

---

&copy;_2026 - Created by Mochammad Jihan Isfalana & Muhammad Rafif Akbar._
