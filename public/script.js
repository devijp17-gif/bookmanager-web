const socket = io();

const listEl = document.getElementById('list');
const addBtn = document.getElementById('addBtn');
const searchBtn = document.getElementById('searchBtn');
const editBtn = document.getElementById('editBtn');

const inputs = {
  name: document.getElementById('name'),
  author: document.getElementById('author'),
  year: document.getElementById('year'),
  pages: document.getElementById('pages'),
  search: document.getElementById('search'),
  searchRes: document.getElementById('searchRes'),
  oldName: document.getElementById('oldName'),
  newName: document.getElementById('newName'),
  newAuthor: document.getElementById('newAuthor'),
  newYear: document.getElementById('newYear'),
  newPages: document.getElementById('newPages')
};

function renderList(books){
  if (!books || books.length === 0) { listEl.innerHTML = '<i>Belum ada buku</i>'; return; }
  listEl.innerHTML = books.map(b => `
    <div class="book-item">
      <strong>${escapeHtml(b.name)}</strong>
      <div class="muted">${escapeHtml(b.author)} — ${escapeHtml(b.year)} — ${escapeHtml(b.pages)}</div>
    </div>
  `).join('');
}

function escapeHtml(s){ return (s||'').toString().replace(/&/g,'&amp;').replace(/</g,'&lt;').replace(/>/g,'&gt;'); }

socket.on('init', renderList);
socket.on('update', renderList);

addBtn.addEventListener('click', ()=>{
  const book = { name: inputs.name.value.trim(), author: inputs.author.value.trim(), year: inputs.year.value.trim(), pages: inputs.pages.value.trim() };
  if(!book.name || !book.author) return alert('Isi nama dan pengarang');
  socket.emit('addBook', book, (res)=>{ if(!res.ok) alert(res.message); else { inputs.name.value=''; inputs.author.value=''; inputs.year.value=''; inputs.pages.value=''; } });
});

searchBtn.addEventListener('click', ()=>{
  const q = inputs.search.value.trim();
  socket.emit('searchBook', q, (results) => {
    if(!results || results.length===0) inputs.searchRes.innerHTML = '<i>Tidak ditemukan</i>';
    else inputs.searchRes.innerHTML = results.map(r=>`<div class="book-item"><strong>${escapeHtml(r.name)}</strong><div class="muted">${escapeHtml(r.author)} — ${escapeHtml(r.year)} — ${escapeHtml(r.pages)}</div></div>`).join('');
  });
});

editBtn.addEventListener('click', ()=>{
  const oldName = inputs.oldName.value.trim();
  const newBook = { name: inputs.newName.value.trim(), author: inputs.newAuthor.value.trim(), year: inputs.newYear.value.trim(), pages: inputs.newPages.value.trim() };
  if(!oldName || !newBook.name) return alert('Isi nama lama dan nama baru');
  socket.emit('editBook', { oldName, newBook }, (res)=>{ if(!res.ok) alert(res.message); else { inputs.oldName.value=''; inputs.newName.value=''; inputs.newAuthor.value=''; inputs.newYear.value=''; inputs.newPages.value=''; } });
});
