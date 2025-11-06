1. Jika perulangan for, inisialisasi i=1 bukan diubah menjadi i=0 apa akibatnya? Mengapa bisa demikian?
2. Jika perulangan for, kondisi i<=N diubah menjadi i > N, apa akibatnya? Mengapa bisa demikian?
3. Jika perulangan for, kondisi step i++ menjadi i-- apa akibatnya? Mengapa bisa demikian?

Jawaban:
1. Maka mulai nya dari 1 bukan 0, misal N=5 yang biasanya mencetak 5 bintang sekarang hanya menjadi 4
2. Maka akan infinity loop karena tidak menemukan kondisi break
3. Jika kondisi nya masih i<=N maka akan terjadi infinity loop, karena tidak pernah menemui kondisi untuk berhenti dan terjadi infinity loop, namun jika sudah di perbaiki seperti (i = N; i > 0; i--) maka akan seperti seolah olah terbalik 