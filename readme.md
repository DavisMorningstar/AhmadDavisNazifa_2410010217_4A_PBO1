# Simulasi Trekking Meratus

Ujian Akhir Semester - Pemrograman Berbasis Objek 1
Universitas Islam Kalimantan Muhammad Arsyad Al Banjari Banjarmasin

**Nama**: AHMAD DAVIS NAZIFA SUBARJA
**NPM**: 2410010217
**Kelas**: 4A NONREG BJM

## Deskripsi Studi Kasus

Program ini adalah simulasi pendakian di kawasan Pegunungan Meratus (Loksado,
Kalimantan Selatan). Pengguna memilih jalur pendakian dengan tingkat kesulitan
berbeda (Mudah, Sedang, Ekstrem), kemudian program mensimulasikan perjalanan
melewati beberapa pos pendakian. Selama perjalanan, stamina pendaki dan
logistik (air & makanan) akan berkurang secara bertahap. Jika stamina atau
logistik habis sebelum mencapai puncak, program akan menampilkan pesan
kegagalan melalui mekanisme exception handling.

## Struktur Program

- `JalurPendakian.java` — abstract class induk jalur pendakian
- `JalurMudah.java`, `JalurSedang.java`, `JalurEkstrem.java` — turunan jalur dengan perhitungan berbeda
- `Pendaki.java` — data & kondisi pendaki
- `Logistik.java` — data & pengelolaan logistik
- `PosPendakian.java` — data pos/checkpoint pendakian
- `StaminaHabisException.java`, `LogistikHabisException.java` — custom exception
- `Main.java` — program utama (input, alur simulasi)

## Cara Menjalankan

1. Buka project di NetBeans
2. Klik kanan `Main.java` → Run File

## Tabel Penilaian (Self-Assessment)

| No | Materi          | Bobot | Bukti Implementasi                                                                 | Nilai |
|----|-----------------|-------|--------------------------------------------------------------------------------------|-------|
| 1  | Class           | 5     | `JalurPendakian`, `Pendaki`, `Logistik`, `PosPendakian`, `Main`, dll                 | 5     |
| 2  | Object          | 5     | `new Pendaki(...)`, `new Logistik(...)`, `new JalurMudah(...)` di `Main.java`       | 5     |
| 3  | Atribut         | 5     | `namaJalur`, `stamina`, `airLiter`, dll pada tiap class                             | 5     |
| 4  | Constructor     | 5     | Semua class memiliki constructor                                                     | 5     |
| 5  | Mutator         | 5     | `setStamina()`, `setAirLiter()`, `setNamaJalur()`, dll                              | 5     |
| 6  | Accessor        | 5     | `getNama()`, `getStamina()`, `getAirLiter()`, dll                                   | 5     |
| 7  | Encapsulation   | 5     | Semua atribut bersifat `private`, diakses lewat getter/setter                        | 5     |
| 8  | Inheritance     | 5     | `JalurMudah`, `JalurSedang`, `JalurEkstrem` mewarisi `JalurPendakian`                | 5     |
| 9  | Polymorphism    | 10    | `hitungWaktuTempuh()` dan `cekResiko()` di-override beda tiap subclass jalur         | 10    |
| 10 | Seleksi         | 5     | `switch` pemilihan jalur, `if`/ternary faktor stamina di tiap subclass               | 5     |
| 11 | Perulangan      | 5     | `for` looping pos pendakian, `for` input perlengkapan                                | 5     |
| 12 | IO Sederhana    | 10    | `Scanner` untuk input nama, stamina, perlengkapan, pilihan jalur                     | 10    |
| 13 | Array           | 15    | `String[] perlengkapan`, `PosPendakian[] daftarPos`                                  | 15    |
| 14 | Error Handling  | 15    | `try-catch-finally`, custom exception `StaminaHabisException` & `LogistikHabisException` | 15    |
|    | **TOTAL**       | **100** |                                                                                      | **100** |

## Link Video Penjelasan

https://youtu.be/dOwfAOa70Fk
