const express = require('express');
const http = require('http');
const { Server } = require('socket.io');
const path = require('path');

const app = express();
const server = http.createServer(app);
const io = new Server(server);

app.use(express.static(path.join(__dirname, 'public')));

const sqlite3 = require('sqlite3').verbose();
const dbPath = path.join(__dirname, 'books.db');
const db = new sqlite3.Database(dbPath);

db.serialize(() => {
  db.run(`CREATE TABLE IF NOT EXISTS books (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT UNIQUE,
    author TEXT,
    year TEXT,
    pages TEXT
  )`);
});

function loadBooks(cb){
  db.all('SELECT name, author, year, pages FROM books ORDER BY id DESC', [], (err, rows) => {
    if(err) return cb([]);
    cb(rows || []);
  });
}

io.on('connection', (socket) => {
  loadBooks((rows) => socket.emit('init', rows));

  socket.on('addBook', (book, cb) => {
    const stmt = db.prepare('INSERT INTO books (name,author,year,pages) VALUES (?,?,?,?)');
    stmt.run([book.name, book.author, book.year, book.pages], function(err){
      if(err){
        const msg = /UNIQUE/.test(err.message) ? 'Buku sudah ada' : err.message;
        cb && cb({ ok:false, message: msg });
      } else {
        loadBooks((rows) => io.emit('update', rows));
        cb && cb({ ok:true });
      }
    });
    stmt.finalize();
  });

  socket.on('editBook', (payload, cb) => {
    const { oldName, newBook } = payload;
    const sql = 'UPDATE books SET name = ?, author = ?, year = ?, pages = ? WHERE LOWER(name) = LOWER(?)';
    db.run(sql, [newBook.name, newBook.author, newBook.year, newBook.pages, oldName], function(err){
      if(err) return cb && cb({ ok:false, message: err.message });
      if(this.changes === 0) return cb && cb({ ok:false, message: 'Buku tidak ditemukan' });
      loadBooks((rows) => io.emit('update', rows));
      cb && cb({ ok:true });
    });
  });

  socket.on('searchBook', (query, cb) => {
    const q = `%${(query||'').trim().toLowerCase()}%`;
    db.all('SELECT name,author,year,pages FROM books WHERE LOWER(name) LIKE ? OR LOWER(author) LIKE ? ORDER BY id DESC', [q,q], (err, rows) => {
      if(err) return cb && cb([]);
      cb && cb(rows || []);
    });
  });

  socket.on('disconnect', () => {});
});

const PORT = process.env.PORT || 3000;
server.listen(PORT, () => console.log(`Server running on http://localhost:${PORT}`));
