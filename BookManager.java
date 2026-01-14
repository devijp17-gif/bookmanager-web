import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

public class BookManager {
    private JFrame frame;
    private JPanel mainPanel;
    private CardLayout cardLayout;
    private JTextField bookNameField;
    private JTextField authorField;
    private JTextField yearField;
    private JTextField pagesField;
    private JTextArea bookListArea;
    private JTextField searchField;
    private JTextField editOldNameField;
    private JTextField editNewNameField;
    private JTextField editAuthorField;
    private JTextField editYearField;
    private JTextField editPagesField;
    private ArrayList<Book> books;

    public BookManager() {
        books = new ArrayList<>();
        initialize();
    }

    private void initialize() {
        frame = new JFrame("BookManager");
        frame.setSize(600, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        JPanel welcomePanel = new JPanel(new BorderLayout());
        JLabel welcomeLabel = new JLabel("Selamat Datang di Book Manager Kelompok 9", JLabel.CENTER);
        welcomePanel.setBackground(Color.pink);
        welcomeLabel.setFont(new Font("Serif", Font.BOLD, 24));

        JButton menuButton = new JButton("Menu");
        menuButton.setBounds(49, 148, 300, 70);
        menuButton.addActionListener(e -> cardLayout.show(mainPanel, "Menu"));
        menuButton.setBackground(Color.lightGray);
        menuButton.setPreferredSize(new Dimension(300, 60));

        welcomePanel.add(welcomeLabel, BorderLayout.CENTER);
        welcomePanel.add(menuButton, BorderLayout.SOUTH);

        JPanel addBookPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        addBookPanel.add(new JLabel("Nama Buku:"), gbc);
        bookNameField = new JTextField(20);
        gbc.gridx = 1;
        addBookPanel.add(bookNameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        addBookPanel.add(new JLabel("Pengarang:"), gbc);
        authorField = new JTextField(20);
        gbc.gridx = 1;
        addBookPanel.add(authorField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        addBookPanel.add(new JLabel("Tahun Terbit:"), gbc);
        yearField = new JTextField(20);
        gbc.gridx = 1;
        addBookPanel.add(yearField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        addBookPanel.add(new JLabel("Jumlah Halaman:"), gbc);
        pagesField = new JTextField(20);
        gbc.gridx = 1;
        addBookPanel.add(pagesField, gbc);

        JButton addButton = new JButton("Tambah Buku");
        gbc.gridx = 1;
        gbc.gridy = 4;
        addButton.setBackground(Color.green);
        gbc.anchor = GridBagConstraints.WEST;
        addBookPanel.add(addButton, gbc);

        JButton backButton1 = new JButton("Kembali");
        gbc.gridx = 2;
        backButton1.setBackground(Color.RED);
        addBookPanel.add(backButton1, gbc);

        bookListArea = new JTextArea(10, 40);
        bookListArea.setEditable(false);
        gbc.gridx = 0; // Kolom pertama
        gbc.gridy = 5; // Baris keenam
        gbc.gridwidth = 3; // Mengambil tiga kolom
        gbc.fill = GridBagConstraints.BOTH;
        addBookPanel.add(new JScrollPane(bookListArea), gbc);

        JPanel searchBookPanel = new JPanel(new GridBagLayout());
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        searchBookPanel.add(new JLabel("Cari Buku:"), gbc);
        searchField = new JTextField(20);
        gbc.gridx = 1;
        searchBookPanel.add(searchField, gbc);

        JButton searchButton = new JButton("Cari");
        gbc.gridx = 2;
        searchButton.setBackground(Color.green);
        searchBookPanel.add(searchButton, gbc);

        JButton backButton2 = new JButton("Kembali");
        gbc.gridx = 2;
        gbc.gridy = 1;
        backButton2.setBackground(Color.RED);
        searchBookPanel.add(backButton2, gbc);

        JTextArea searchResultArea = new JTextArea(10, 40);
        searchResultArea.setEditable(false);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 3;
        gbc.fill = GridBagConstraints.BOTH;
        searchBookPanel.add(new JScrollPane(searchResultArea), gbc);

        JPanel editBookPanel = new JPanel(new GridBagLayout());
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        editBookPanel.add(new JLabel("Nama Buku Lama:"), gbc);
        editOldNameField = new JTextField(20);
        gbc.gridx = 1;
        editBookPanel.add(editOldNameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        editBookPanel.add(new JLabel("Nama Baru:"), gbc);
        editNewNameField = new JTextField(20);
        gbc.gridx = 1;
        editBookPanel.add(editNewNameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        editBookPanel.add(new JLabel("Pengarang Baru:"), gbc);
        editAuthorField = new JTextField(20);
        gbc.gridx = 1;
        editBookPanel.add(editAuthorField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        editBookPanel.add(new JLabel("Tahun Terbit Baru:"), gbc);
        editYearField = new JTextField(20);
        gbc.gridx = 1;
        editBookPanel.add(editYearField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        editBookPanel.add(new JLabel("Jumlah Halaman:"), gbc);
        editPagesField = new JTextField(20);
        gbc.gridx = 1;
        editBookPanel.add(editPagesField, gbc);

        JButton editButton = new JButton("Edit Buku");
        gbc.gridx = 1;
        gbc.gridy = 5;
        editButton.setBackground(Color.green);
        gbc.anchor = GridBagConstraints.WEST;
        editBookPanel.add(editButton, gbc);

        JButton backButton3 = new JButton("Kembali");
        gbc.gridx = 2;
        backButton3.setBackground(Color.red);
        editBookPanel.add(backButton3, gbc);

        JPanel menuPanel = new JPanel(new GridLayout(4, 1));
        JButton addBookMenuButton = new JButton("Tambah Buku");
        addBookMenuButton.addActionListener(e -> cardLayout.show(mainPanel, "Tambah Buku"));
        JButton searchBookMenuButton = new JButton("Cari Buku");
        searchBookMenuButton.addActionListener(e -> cardLayout.show(mainPanel, "Cari Buku"));
        JButton editBookMenuButton = new JButton("Edit Buku");
        editBookMenuButton.addActionListener(e -> cardLayout.show(mainPanel, "Edit Buku"));
        JButton exitButton = new JButton("Keluar");
        exitButton.addActionListener(e -> System.exit(0));
        menuPanel.add(addBookMenuButton);
        menuPanel.add(searchBookMenuButton);
        menuPanel.add(editBookMenuButton);
        menuPanel.add(exitButton);

        mainPanel.add(welcomePanel, "Welcome");
        mainPanel.add(addBookPanel, "Tambah Buku");
        mainPanel.add(searchBookPanel, "Cari Buku");
        mainPanel.add(editBookPanel, "Edit Buku");
        mainPanel.add(menuPanel, "Menu");

        frame.add(mainPanel, BorderLayout.CENTER);
        addButton.addActionListener(e -> addBook());
        backButton1.addActionListener(e -> cardLayout.show(mainPanel, "Menu"));
        searchButton.addActionListener(e -> searchBook());
        backButton2.addActionListener(e -> cardLayout.show(mainPanel, "Menu"));
        editButton.addActionListener(e -> editBook());
        backButton3.addActionListener(e -> cardLayout.show(mainPanel, "Menu"));
        searchField.addActionListener(e -> searchBook());
        bookNameField.addActionListener(e -> addBook());
        frame.setVisible(true);
    }

    private void addBook() {
        String bookName = bookNameField.getText();
        String author = authorField.getText();
        String year = yearField.getText();
        String pages = pagesField.getText();
        if (!bookName.isEmpty() && !author.isEmpty() && !year.isEmpty() && !pages.isEmpty() && !containsBook(bookName)) {
            books.add(new Book(bookName, author, year, pages));
            updateBookList();
            bookNameField.setText("");
            authorField.setText("");
            yearField.setText("");
            pagesField.setText("");
        } else if (containsBook(bookName)) {
            JOptionPane.showMessageDialog(frame, "Buku sudah ada.", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(frame, "Semua bidang harus diisi.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void searchBook() {
        String searchQuery = searchField.getText();
        if (!searchQuery.isEmpty()) {
            StringBuilder searchResults = new StringBuilder();
            for (Book book : books) {
                if (book.getName().equalsIgnoreCase(searchQuery)) {
                    searchResults.append("Nama Buku: ").append(book.getName())
                                 .append("\nPengarang: ").append(book.getAuthor())
                                 .append("\nTahun Terbit: ").append(book.getYear())
                                 .append("\nJumlah Halaman: ").append(book.getPages());
                                 }
            }
            if (searchResults.length() > 0) {
                JOptionPane.showMessageDialog(frame, searchResults.toString(), "Hasil Pencarian", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(frame, "Buku tidak ditemukan.", "Hasil Pencarian", JOptionPane.INFORMATION_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(frame, "Masukkan nama buku untuk mencari.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateBookList() {
        StringBuilder bookListText = new StringBuilder();
        for (Book book : books) {
            bookListText.append("Nama Buku: ").append(book.getName())
                        .append("\nPengarang: ").append(book.getAuthor())
                        .append("\nTahun Terbit: ").append(book.getYear())
                        .append("\nJumlah Halaman: ").append(book.getPages()).append("\n");
        }
        bookListArea.setText(bookListText.toString());
    }

    private boolean containsBook(String bookName) {
        for (Book book : books) {
            if (book.getName().equalsIgnoreCase(bookName)) {
                return true;
            }
        }
        return false;
    }

    private void editBook() {
        String oldName = editOldNameField.getText();
        String newName = editNewNameField.getText();
        String newAuthor = editAuthorField.getText();
        String newYear = editYearField.getText();
        String newPages = editPagesField.getText();
        if (!oldName.isEmpty() && !newName.isEmpty() && !newAuthor.isEmpty() && !newYear.isEmpty() && !newPages.isEmpty() && containsBook(oldName)) {
            for (Book book : books) {
                if (book.getName().equalsIgnoreCase(oldName)) {
                    book.setName(newName);
                    book.setAuthor(newAuthor);
                    book.setYear(newYear);
                    book.setPages(newPages);
                    break;
                }
            }
            updateBookList();
            editOldNameField.setText("");
            editNewNameField.setText("");
            editAuthorField.setText("");
            editYearField.setText("");
            editPagesField.setText("");
        } else if (!containsBook(oldName)) {
            JOptionPane.showMessageDialog(frame, "Buku tidak ditemukan.", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(frame, "Semua bidang harus diisi.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BookManager());
    }

    class Book {
        private String name;
        private String author;
        private String year;
        private String pages;

        public Book(String name, String author, String year, String pages) {
            this.name = name;
            this.author = author;
            this.year = year;
            this.pages = pages;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getAuthor() {
            return author;
        }

        public void setAuthor(String author) {
            this.author = author;
        }

        public String getYear() {
            return year;
        }

        public void setYear(String year) {
            this.year = year;
        }

        public String getPages() {
            return pages;
        }

        public void setPages(String pages) {
            this.pages = pages;
        }
    }
}
