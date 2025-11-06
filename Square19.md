1. Perhatikan perulangan luar. Jika pada sintaks for, inisialisasi iOuter=1 diubah menjadi iOuter=0, apa yang akibatnya? Mengapa bisa demikian? 
2. Kembalikan program semula dimana inisialisasi iOuter=1. Kemudian perhatikan perulangan dalam, Jika pada sintaks for, inisialisasi i=1 diubah menjadi i=0, apa yang akibatnya? Mengapa bisa demikian? 
3. Jadi, apakah perbedaan kegunaan antara perulangan luar dengan perulangan yang berada didalamnya? 
4. Mengapa perlu ditambahkan sintaks System.out.println(); di bawah perulangan dalam? Apa akibatnya jika sintaks tersebut dihilangkan? 5. Silakan commit dan push ke repository Anda.

Jawaban:
1. Jika iOuter = 0, program tetap jalan normal dan mencetak n baris bintang. Tapi kalau iOuter = 1, barisnya jadi n - 1 karena mulai dari 1 bukan 0.
2. Kalau i = 0, bintang per baris ada n buah, sedangkan kalau i = 1, jadi n - 1 bintang. Karena loop-nya mulai dari 1, satu iterasi pertama dilewati.
3. Perulangan luar mengatur baris, sedangkan perulangan dalam mengatur kolom atau jumlah bintang tiap baris.
4. System.out.println(); dipakai supaya setelah satu baris bintang selesai, kursor pindah ke baris baru. Kalau dihapus, semua bintang nyambung di satu baris. 