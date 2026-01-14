public class Book {
  private Long id;
  private String name;
  private String author;
  private String year;
  private String pages;
  // getters/setters + constructors
}
@Service
public class BookService {
  private final Map<Long, Book> store = new ConcurrentHashMap<>();
  private final AtomicLong seq = new AtomicLong(1);

  public List<Book> findAll() { return new ArrayList<>(store.values()); }
  public Book save(Book b) {
    long id = seq.getAndIncrement(); b.setId(id); store.put(id, b); return b;
  }
  public List<Book> findByName(String name) {
    return store.values().stream()
      .filter(x -> x.getName().equalsIgnoreCase(name))
      .collect(Collectors.toList());
  }
  public Optional<Book> update(Long id, Book updated) {
    if (!store.containsKey(id)) return Optional.empty();
    updated.setId(id);
    store.put(id, updated);
    return Optional.of(updated);
  }
}

@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "*") // dev only
public class BookController {
  private final BookService svc;
  public BookController(BookService svc){this.svc=svc;}

  @GetMapping
  public List<Book> list(@RequestParam(required=false) String name){
    if (name != null && !name.isBlank()) return svc.findByName(name);
    return svc.findAll();
  }

  @PostMapping
  public ResponseEntity<Book> create(@RequestBody Book b){
    Book created = svc.save(b);
    return ResponseEntity.status(HttpStatus.CREATED).body(created);
  }

  @PutMapping("/{id}")
  public ResponseEntity<Book> update(@PathVariable Long id, @RequestBody Book b){
    return svc.update(id, b)
      .map(book -> ResponseEntity.ok(book))
      .orElseGet(() -> ResponseEntity.notFound().build());
  }
}

# if Maven
mvn spring-boot:run

# or run packaged jar
mvn package
java -jar target/yourapp.jar

async function fetchBooks() {
  const res = await fetch('http://localhost:8080/api/books');
  return await res.json();
}
async function addBook(book) {
  const res = await fetch('http://localhost:8080/api/books', {
    method: 'POST',
    headers: {'Content-Type':'application/json'},
    body: JSON.stringify(book)
  });
  return await res.json();
}
async function searchByName(name) {
  const res = await fetch(`http://localhost:8080/api/books?name=${encodeURIComponent(name)}`);
  return await res.json();
}
async function editBook(id, updated) {
  const res = await fetch(`http://localhost:8080/api/books/${id}`, {
    method: 'PUT',
    headers: {'Content-Type':'application/json'},
    body: JSON.stringify(updated)
  });
  return res.ok;
}
