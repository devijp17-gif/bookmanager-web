# Book Manager — Realtime Web

Ringkasan: konversi aplikasi Java Swing menjadi web realtime sederhana menggunakan Node.js + Express + Socket.IO. Aplikasi menyimpan data buku di memori (sementara) dan memperbarui semua klien secara realtime.

Run lokal:

1. Pastikan Node.js terpasang (v14+).
2. Buka terminal di folder proyek (`c:/Users/TODAY/Downloads/percobaan bok`).

```powershell
npm install
npm start
```

3. Buka browser ke `http://localhost:3000`.

Deploy:
- Gunakan layanan seperti Railway, Render, atau Heroku (push repo dan jalankan `npm install` + `npm start`). Pastikan port dikonfigurasi via `process.env.PORT` (sudah diset di `server.js`).

Catatan:
- Data disimpan di memori: server restart akan menghapus daftar buku. Untuk penyimpanan permanen tambahkan database (SQLite / PostgreSQL / MongoDB).
 - Data disimpan di `books.db` menggunakan SQLite (ditambahkan untuk persistensi). Server akan menyimpan dan mengambil data dari database ini sehingga restart tidak menghapus daftar buku.

Database file: `books.db` akan dibuat di folder proyek saat server pertama kali dijalankan.
