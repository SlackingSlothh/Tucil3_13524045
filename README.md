# Ice Sliding Puzzle Solver

## Penjelasan Singkat

Program ini adalah solver untuk permainan **Ice Sliding Puzzle**. Pemain bergerak di atas es dan akan terus meluncur ke satu arah sampai berhenti karena batu, keluar map, mencapai tujuan, atau kondisi lain sesuai aturan puzzle.

Program mencari solusi menggunakan algoritma pathfinding:

- UCS
- GBFS
- A\*

Output program menampilkan urutan gerakan, total cost solusi, visualisasi setiap step, waktu eksekusi, dan jumlah iterasi.

## Requirement

Requirement yang dibutuhkan:

- Java JDK 17 atau lebih baru
- Apache Maven

Dependency test menggunakan JUnit 5 dan akan diunduh otomatis oleh Maven.

## Kompilasi Program

Jalankan perintah berikut dari root folder proyek:

```bash
mvn compile
```

Untuk menjalankan semua test:

```bash
mvn test
```

## Cara Menjalankan Program

Jalankan program dengan:

```bash
mvn exec:java -Dexec.mainClass="com.iceslidingpuzzle.Main"
```

Jika plugin `exec-maven-plugin` belum tersedia, alternatifnya:

```bash
mvn compile
java -cp target/classes com.iceslidingpuzzle.Main
```

Program akan meminta input melalui CLI:

```text
>> Masukkan file input :
>> Algoritma apa yang anda pilih? (UCS/GBFS/A*)
>> Heuristic apa yang anda pilih? (H1/H2/H3)
```

Pilihan heuristic diminta untuk algoritma `GBFS` dan `A*`.

Setelah solusi ditampilkan, program juga menyediakan:

- Playback solusi
- Penyimpanan solusi ke file output
- Opsi menjalankan program lagi

Pada mode playback, masukkan salah satu command berikut:

- `NEXT` untuk maju satu step
- `PREV` untuk mundur satu step
- angka step, misalnya `3`, untuk lompat ke step tertentu
- `QUIT` untuk keluar dari playback

## Format File Input

Contoh file input:

```text
1 4
Z0OX
1 1 1 1
```

Baris pertama berisi ukuran map: `jumlah_baris jumlah_kolom`.

Bagian map menggunakan simbol:

- `Z` posisi awal
- `O` posisi tujuan
- `X` batu / tembok
- `L` lava
- `*` es biasa
- `0` sampai `9` blok bernomor

Setelah map, masukkan matriks cost dengan ukuran yang sama seperti map.

## Author

Ahmad Zaky Robbani - 13524045
ahmadzakyrobbani@gmail.com
13524045@std.stei.itb.ac.id
