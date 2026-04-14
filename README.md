# Praktikum Inheritance (OOP Java)

##  Deskripsi

Program ini dibuat untuk mengimplementasikan konsep **Object-Oriented Programming (OOP)** khususnya **inheritance (pewarisan)** dan **encapsulation** dalam bahasa Java.

Terdapat beberapa class yang saling berhubungan:

* `Manusia` sebagai superclass
* `MahasiswaFILKOM`, `Pekerja`, dan `Manager` sebagai subclass

Program ini juga menghitung **pendapatan** berdasarkan atribut dan aturan yang telah ditentukan.

## Struktur Class

### 1. **Manusia (Superclass)**

Atribut:

* `nama`
* `nik`
* `jenisKelamin`
* `menikah`

Method:

* `getTunjangan()`
* `getPendapatan()`
* Getter & Setter
* `toString()`

### 2. **MahasiswaFILKOM (Subclass Manusia)**

Atribut:

* `nim`
* `ipk`

Method:

* `getBeasiswa()`
* `getStatus()`
* Override `getPendapatan()`
* `toString()`

### 3. **Pekerja (Subclass Manusia)**

Atribut:

* `gaji`
* `tahunMasuk`
* `jumlahAnak`

Method:

* `getBonus()`
* `getGaji()`
* Override `getPendapatan()`
* `toString()`

### 4. **Manager (Subclass Pekerja)**

Atribut:

* `departemen`

Method:

* Override `getPendapatan()` (tambahan 10% dari gaji)
* `toString()`

## Konsep yang Digunakan

* **Inheritance** → Pewarisan antar class
* **Encapsulation** → Penggunaan atribut private + getter/setter
* **Polymorphism** → Override method (`getPendapatan()`, `toString()`)
* **Abstraction** → Pemisahan tanggung jawab tiap class

---

## Aturan Perhitungan

### Tunjangan (Manusia)

* Laki-laki menikah → 25
* Perempuan menikah → 20
* Belum menikah → 15

### Beasiswa (Mahasiswa)

* IPK 3.0 – 3.5 → 50
* IPK 3.5 – 4.0 → 75

### Pekerja

* Bonus:

  * 0–5 tahun → 5%
  * 5–10 tahun → 10%
  * > 10 tahun → 15%
* Tunjangan anak → 20 per anak

### Manager

* Tambahan: **10% dari gaji pokok**

## Cara Menjalankan Program

1. Compile semua file:

```
javac *.java
```

2. Jalankan:

```
java MainTest
```

---

## 🧪 Test Case

Program menguji:

* Manusia (3 kondisi)
* Mahasiswa (3 kategori IPK)
* Pekerja (berdasarkan lama kerja & jumlah anak)
* Manager (dengan tambahan tunjangan)

## 🎯 Kesimpulan

Program ini menunjukkan bagaimana konsep inheritance dapat digunakan untuk:

* Menghindari duplikasi kode
* Mengorganisir struktur program
* Mempermudah pengembangan sistem
