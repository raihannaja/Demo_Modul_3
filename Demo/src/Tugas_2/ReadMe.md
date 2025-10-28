# 🚗 Parking System – Java Refactoring Example

## 📘 Deskripsi Proyek
Proyek **Parking System** ini merupakan implementasi sederhana sistem parkir menggunakan bahasa **Java**.  
Tujuan utama proyek ini adalah untuk **mendemonstrasikan 7 jenis teknik refactoring** dalam kode yang bersih, terstruktur, dan mudah dipelihara.

## 🧩 Perubahan
1. **Encapsulate Field** – Menyembunyikan atribut dengan akses private dan menyediakan getter/setter.
2. **Introduce Constant** – Menggunakan konstanta untuk nilai tetap seperti tarif parkir.
3. **Extract Method** – Memecah logika menjadi metode kecil agar lebih mudah dibaca.
4. **Inline Variable** – Menghapus variabel sementara yang tidak perlu.
5. **Rename Method** – Memberi nama metode yang lebih deskriptif dan jelas.
6. **Encapsulate Field (in another class)** – Diterapkan pada kelas `ParkingSession`.
7. **Move Method** – Memindahkan `main()` ke kelas baru agar lebih modular.


## ⚙️ Cara Menjalankan Program
1. Buka terminal atau IDE seperti IntelliJ / NetBeans / VS Code.
2. Pastikan Anda berada di dalam folder proyek `Tugas_2/`.
3. Jalankan perintah berikut:
   ```bash
   javac ParkingSystem.java
   java Tugas_2.Main

##  💻 Contoh Output
```
Vehicle Plate : B 1234 XYZ
Entry Time    : 9.0
Exit Time     : 12.0
Duration      : 3.0 hours
Total parking fee: Rp9000.0
