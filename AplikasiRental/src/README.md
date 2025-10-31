#  System Rental

Project ini dibuat untuk mensimulasikan sistem penyewaan mobil sederhana berbasis **Java Console**.
Tujuannya biar user bisa nyewa mobil dengan memasukkan nama, nomor telepon, lalu memilih mobil yang mau disewa lengkap dengan lama hari dan metode pembayaran.

---

##  Fitur Utama

* Menambahkan daftar mobil yang bisa disewa.
* Input data pelanggan (nama & nomor HP).
* Validasi agar nomor HP hanya berisi angka.
* Menyewa mobil dengan memilih durasi dan metode pembayaran.
* Menampilkan detail penyewaan (nama, item, harga, tanggal, dan total biaya).
* Melihat daftar penyewaan milik pelanggan.

---

##  Penjelasan Singkat Program

* Program utama dijalankan lewat `AplikasiRental.java`.
* Class utama:

    * **Item.java** → Menyimpan data mobil (kode, nama, harga per hari).
    * **Customer.java** → Menyimpan data pelanggan.
    * **PhoneNumber.java** → Validasi agar nomor HP hanya berupa angka.
    * **Rental.java** → Menyimpan dan menampilkan detail transaksi penyewaan.
    * **AplikasiRental.java** → Mengatur alur utama (input, menu, transaksi).

---

##  Contoh Alur Penggunaan

1. Jalankan program.
2. Masukkan nama dan nomor telepon.
3. Pilih mobil dari daftar.
4. Tentukan berapa hari mau disewa.
5. Pilih metode pembayaran (Cash / Transfer / E-Wallet).
6. Program akan menampilkan detail penyewaan lengkap.

---

##  Pengembang

Nama: **Fa'al Ithaf Nida Nibras**
Proyek: **SystemRental**
Tujuan: Tugas Praktikum latihan membuat program Java berbasis objek di **IntelliJ IDEA**.

---


## Contoh OUTPUT
```
Welcome to the Rental System!
Enter your name to proceed: Fa'al Ithaf
Enter your phone number : 081231116799
Hello, Fa'al Ithaf! You can now rent items.

--- Customer Menu ---
1. View Items
2. Rent Item
3. View My Rentals
4. Exit
   Choose an option: 2

=== Available Items ===
1. A001 - Brio (Rp 250,000.00 per day)
2. A002 - Jazz (Rp 200,000.00 per day)
3. B001 - Pajero Sport (Rp 500,000.00 per day)
4. B002 - Fortuner (Rp 500,000.00 per day)
   Choose item (number): 2
   Enter rental days: 3

Choose payment method:
1. Cash
2. Bank Transfer
3. E-Wallet
   Enter your choice: 2

=== Rental Details ===
Customer ID   : C1
Name          : Fa'al Ithaf
Phone         : 081231116799
Item          : Jazz (A002)
Price/Day     : Rp200,000
Days Rented   : 3
Start Date    : 31-10-2025
Total Cost    : Rp600,000
Payment       : Bank Transfer
========================

--- Customer Menu ---
1. View Items
2. Rent Item
3. View My Rentals
4. Exit
   Choose an option: 3

--- Customer Info ---
Name: Fa'al Ithaf
Phone: 081231116799

=== Rental Details ===
Customer ID   : C1
Name          : Fa'al Ithaf
Phone         : 081231116799
Item          : Jazz (A002)
Price/Day     : Rp200,000
Days Rented   : 3
Start Date    : 31-10-2025
Total Cost    : Rp600,000
Payment       : Bank Transfer
========================

--- Customer Menu ---
1. View Items
2. Rent Item
3. View My Rentals
4. Exit
   Choose an option: 4
   Thank you for using the Rental System!
 ```
---

##  Catatan

* Nomor telepon wajib angka, kalau tidak, input akan ditolak.
* Data pelanggan dan rental disimpan sementara (tidak permanen).
---

