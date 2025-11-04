# TESTUKL2
# Program Perhitungan Faktorial Bilangan

## 🧩 Deskripsi Singkat
Program **TestUKLS2** adalah program sederhana berbasis **Java** yang digunakan untuk menghitung **faktorial dari sebuah bilangan bulat positif**.  
Program ini meminta input dari pengguna, melakukan validasi agar bilangan tidak negatif, kemudian menghitung nilai faktorial menggunakan perulangan **for**.

---

## ⚙️ Cara Kerja Program

1. **Input Bilangan dari Pengguna**
   - Program meminta pengguna memasukkan bilangan bulat positif:
     ```java
     System.out.print("Masukkan bilangan bulat positif: ");
     int n = input.nextInt();
     ```

2. **Validasi Input**
   - Jika bilangan yang dimasukkan **kurang dari 0**, program akan menampilkan pesan kesalahan:
     ```java
     if (n < 0) {
         System.out.println("Bilangan harus positif!");
     }
     ```

3. **Menghitung Faktorial**
   - Jika bilangan valid, program menggunakan **loop for** untuk menghitung hasil faktorial:
     ```java
     long faktorial = 1;
     for (int i = 1; i <= n; i++) {
         faktorial *= i;
     }
     ```
   - Faktorial dihitung dengan mengalikan semua bilangan dari 1 hingga n.  
     Contoh: `5! = 1 × 2 × 3 × 4 × 5 = 120`.

4. **Menampilkan Hasil**
   - Setelah perhitungan selesai, hasil faktorial ditampilkan ke layar:
     ```java
     System.out.println("Faktorial dari " + n + " adalah: " + faktorial);
     ```

---

## 🧮 Contoh Output
Masukkan bilangan bulat positif: 5
Faktorial dari 5 adalah: 120
Masukkan bilangan bulat positif: -2
Bilangan harus positif


---

## 💡 Kesimpulan
Program ini memperlihatkan penggunaan:
- **Perulangan (for loop)** untuk proses perhitungan berulang.  
- **Validasi input** untuk memastikan data yang dimasukkan benar.  
- **Tipe data long** untuk menampung hasil faktorial yang besar.

Cocok sebagai latihan dasar logika perulangan dan validasi data di Java.

---

## 🖥️ Cara Menjalankan
1. Simpan kode dalam file: `TestUKLS2.java`
2. Kompilasi program dengan perintah:
3. Jalankan program

   <img width="554" height="43" alt="Screenshot 2025-11-04 103701" src="https://github.com/user-attachments/assets/238effe1-c9f5-44ac-9733-3ff562fdb146" />

