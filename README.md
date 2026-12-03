# Project_UTS_Motor_Chopper
Project pengganti UTS

2. Latar Belakang
Motor chopper adalah motor modifikasi dengan ciri khas rangka panjang, garpu depan memanjang, dan tampilan yang dibuat sesuai selera pemiliknya. Karena banyak bagian yang diubah, seperti mesin, knalpot, velg, dan jok, pemilik motor chopper biasanya menghadapi beberapa masalah praktis.
•	Konsumsi BBM tidak menentu. Perubahan mesin dan bobot membuat konsumsi bahan bakar sulit diperkirakan, sehingga perlu dihitung dalam km per liter dan biaya per km.
•	Kecepatan berkendara perlu dipantau. Motor modifikasi umumnya kurang stabil pada kecepatan tinggi, sehingga data kecepatan perlu dianalisis agar tetap aman.
•	Biaya modifikasi mudah membengkak. Komponen dibeli satu per satu, sehingga total biaya perlu dihitung dan dibandingkan dengan anggaran.

Untuk membantu menyelesaikan masalah tersebut, dibuat program console berbasis menu menggunakan bahasa Java. Program menghitung performa BBM, menganalisis data kecepatan, dan mengestimasi biaya modifikasi berdasarkan input pengguna. Proyek ini juga menjadi sarana menerapkan konsep algoritma pemrograman: algoritma, flowchart, input-output, operator, percabangan, perulangan, fungsi, dan validasi input.
3. Rumusan Masalah
•	Bagaimana menghitung konsumsi BBM (km/L), biaya BBM, dan jarak tempuh satu tangki motor chopper?
•	Bagaimana menganalisis sekumpulan data kecepatan untuk mengetahui nilai minimum, maksimum, rata-rata, dan status keselamatan?
•	Bagaimana menghitung total biaya modifikasi dan membandingkannya dengan anggaran yang tersedia?
•	Bagaimana membuat program yang menangani input tidak valid dan dapat digunakan berulang melalui menu?
4. Tujuan
•	Membuat program console berbahasa Java untuk menghitung performa BBM, menganalisis kecepatan, dan mengestimasi biaya modifikasi motor chopper.
•	Menerapkan algoritma, pseudocode, flowchart, percabangan, perulangan, fungsi, dan validasi input.
•	Menguji program menggunakan beberapa skenario, termasuk input tidak valid.
5. Analisis Kebutuhan
a. Data masukan
•	Pilihan menu (bilangan bulat 1 - 5).
•	Menu 1: jarak tempuh (km), BBM terpakai (liter), harga BBM per liter (Rp), kapasitas tangki (liter).
•	Menu 2: jumlah data n (1 - 20) dan kecepatan tiap data (km/jam).
•	Menu 3: jumlah komponen (1 - 10), nama dan harga tiap komponen (Rp), serta anggaran (Rp).
b. Proses perhitungan
•	Menu 1: konsumsi = jarak / BBM; biaya = BBM x harga; biaya per km = biaya / jarak; jarak 1 tangki = konsumsi x tangki.
•	Menu 2: total, rata-rata = total / n, nilai minimum dan maksimum, serta penghitungan jumlah data pada tiap kategori kecepatan.
•	Menu 3: total biaya = jumlah seluruh harga komponen, komponen termahal, rata-rata per komponen, dan selisih terhadap anggaran.
c. Keluaran
•	Menu 1: konsumsi (km/L), total biaya, biaya per km, jarak 1 tangki, kategori efisiensi (BOROS / NORMAL / IRIT), dan saran.
•	Menu 2: tabel data, min, max, rata-rata, jumlah PELAN / SEDANG / KENCANG, dan status (AMAN / WASPADA / BAHAYA).
•	Menu 3: rincian biaya, total, komponen termahal, rata-rata, dan status anggaran (CUKUP / KURANG).
d. Kondisi khusus dan validasi
•	Angka negatif ditolak dengan pesan kesalahan.
•	Pembagi bernilai nol (BBM, jarak, tangki) ditolak untuk mencegah pembagian dengan nol.
•	Jumlah data di luar batas ditolak (kecepatan 1 - 20, komponen 1 - 10).
•	Pilihan menu di luar 1 - 5 ditolak, lalu menu ditampilkan kembali.
•	Input yang bukan angka diminta ulang sampai benar. Nama komponen tidak boleh kosong.
Batas kategori yang digunakan
Besaran	Kategori	Kondisi
Konsumsi BBM	BOROS	< 15 km/L
Konsumsi BBM	NORMAL	15 - 25 km/L
Konsumsi BBM	IRIT	> 25 km/L
Kecepatan	PELAN	< 40 km/jam
Kecepatan	SEDANG	40 - 80 km/jam
Kecepatan	KENCANG	> 80 km/jam
 
6. Perancangan Algoritma
a. Algoritma
1.	Mulai.
2.	Tampilkan menu utama (1-5), lalu baca pilihan.
3.	Jika pilihan = 1: baca jarak, BBM, harga, dan tangki; hitung km/L, biaya, dan jarak 1 tangki; tampilkan hasil dan kategori.
4.	Jika pilihan = 2: baca n (1-20); ulangi baca kecepatan sebanyak n; hitung min, max, rata-rata, dan jumlah per kategori; tampilkan status.
5.	Jika pilihan = 3: baca jumlah komponen (1-10); ulangi baca nama dan harga; hitung total; bandingkan dengan anggaran.
6.	Jika pilihan = 4: tampilkan informasi program.
7.	Jika pilihan = 5: tampilkan pesan selesai.
8.	Jika pilihan di luar 1-5: tampilkan pesan error.
9.	Jika pilihan bukan 5: tekan Enter, kembali ke langkah 2.
10.	Selesai.
b. Pseudocode
ALGORITMA Main
  ULANGI
    TAMPILKAN menu utama
    BACA pilihan
    PILIH pilihan
      1 : JALANKAN MenuPerformaBBM
      2 : JALANKAN MenuAnalisisKecepatan
      3 : JALANKAN MenuBiayaModifikasi
      4 : JALANKAN TampilkanInfo
      5 : TAMPILKAN "Program selesai"
      LAINNYA : TAMPILKAN "Pilihan menu tidak valid"
    AKHIR PILIH
    JIKA pilihan != 5 MAKA TUNGGU Enter
  SAMPAI pilihan = 5
SELESAI
 
PROSEDUR MenuPerformaBBM
  BACA jarak, bbm, tangki (> 0) ; BACA harga (>= 0)
  konsumsi <- jarak / bbm
  biaya <- bbm * harga
  biayaKm <- biaya / jarak
  jarakMax <- konsumsi * tangki
  TAMPILKAN hasil dan klasifikasiBBM(konsumsi)
 
PROSEDUR MenuAnalisisKecepatan
  ULANGI BACA n SAMPAI 1 <= n <= 20
  total <- 0 ; idxMax <- 0
  UNTUK k <- 0 SAMPAI n-1
    BACA kec[k] (>= 0)
    total <- total + kec[k]
    JIKA kec[k] > kec[idxMax] MAKA idxMax <- k
    hitung jumlah PELAN / SEDANG / KENCANG
  AKHIR UNTUK
  cari min ; rata <- total / n
  TAMPILKAN hasil
  JIKA jmlKencang > 0 DAN rata > 80 MAKA "BAHAYA"
  JIKA TIDAK JIKA jmlKencang > 0 MAKA "WASPADA"
  JIKA TIDAK "AMAN"
 
PROSEDUR MenuBiayaModifikasi
  ULANGI BACA n SAMPAI 1 <= n <= 10
  total <- 0 ; k <- 0
  SELAMA k < n
    BACA nama[k] (tidak boleh kosong)
    BACA harga[k] (>= 0)
    total <- total + harga[k] ; cek termahal ; k <- k + 1
  AKHIR SELAMA
  BACA anggaran
  JIKA anggaran >= total MAKA "CUKUP, sisa" JIKA TIDAK "KURANG"
c. Flowchart
<img width="688" height="795" alt="image" src="https://github.com/user-attachments/assets/561b97f3-3238-4efe-92d8-5bff26f30884" />
