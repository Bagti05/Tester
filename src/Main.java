/**
 * Program sederhana untuk mendemonstrasikan konsep-konsep
 * Object-Oriented Programming (OOP) dalam Java, seperti:
 * <ul>
 *     <li>Encapsulation</li>
 *     <li>Extract Method</li>
 *     <li>Simplify Conditional</li>
 *     <li>Introduce Variable</li>
 *     <li>Move Method</li>
 * </ul>
 *
 * <p>Program ini terdiri dari empat kelas utama:
 * {@code Book}, {@code Member}, {@code Library}, dan {@code MainApp}.</p>
 *
 * @author
 * @version 1.0
 */
public class Main {

    /**
     * Metode utama untuk menjalankan program.
     *
     * @param args argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {
        // ✅ INTRODUCE VARIABLE (nama variabel lebih jelas)
        Book javaBook = new Book("Pemrograman Java", "Bagti", 120000);
        Member member = new Member("Andi", 1, javaBook);
        Library library = new Library("Perpustakaan UMM", "Tlogomas", member);

        library.showLibrary();
        System.out.println();

        javaBook.borrowBook();
        javaBook.printDetails();
    }
}

/**
 * Kelas {@code Book} merepresentasikan sebuah buku di perpustakaan.
 * Menerapkan prinsip <b>Encapsulation</b> dengan atribut private,
 * serta metode bantu untuk mencetak informasi buku.
 */
class Book {
    // ✅ ENCAPSULATION (semua atribut jadi private)
    private String title;
    private String author;
    private double price;
    private boolean isBorrowed;

    /**
     * Konstruktor untuk membuat objek {@code Book} baru.
     *
     * @param title  judul buku
     * @param author penulis buku
     * @param price  harga buku
     */
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.isBorrowed = false;
    }

    /**
     * Menandai buku sebagai dipinjam dan mencetak pesan peminjaman.
     */
    public void borrowBook() {
        isBorrowed = true;
        printBorrowMessage();
    }

    /**
     * Mencetak pesan bahwa buku telah dipinjam.
     */
    private void printBorrowMessage() {
        System.out.println(title + " has been borrowed.");
    }

    /**
     * Mencetak detail buku seperti judul, penulis, harga, dan status pinjam.
     */
    public void printDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("Borrowed: " + (isBorrowed ? "Yes" : "No"));
    }

    /**
     * Mengambil judul buku.
     *
     * @return judul buku
     */
    public String getTitle() {
        return title;
    }

    /**
     * Mengambil status peminjaman buku.
     *
     * @return {@code true} jika buku sedang dipinjam, {@code false} jika tidak
     */
    public boolean getIsBorrowed() {
        return isBorrowed;
    }
}

/**
 * Kelas {@code Member} merepresentasikan anggota perpustakaan
 * yang dapat meminjam buku.
 */
class Member {
    // ✅ ENCAPSULATION
    private String name;
    private int id;
    private Book borrowedBook;

    /**
     * Konstruktor untuk membuat objek {@code Member} baru.
     *
     * @param name         nama anggota
     * @param id           ID anggota
     * @param borrowedBook buku yang dipinjam anggota
     */
    public Member(String name, int id, Book borrowedBook) {
        this.name = name;
        this.id = id;
        this.borrowedBook = borrowedBook;
    }

    /**
     * Menampilkan detail anggota dan informasi buku yang dipinjam.
     */
    public void showDetails() {
        printMemberInfo();
        printBorrowedBookInfo();
    }

    /**
     * Mencetak informasi dasar anggota seperti nama dan ID.
     */
    private void printMemberInfo() {
        System.out.println("Member Name: " + name);
        System.out.println("ID: " + id);
    }

    /**
     * Mencetak informasi buku yang sedang dipinjam oleh anggota.
     */
    private void printBorrowedBookInfo() {
        System.out.println("Borrowed Book: " + borrowedBook.getTitle());
    }

    /**
     * Mengubah buku yang sedang dipinjam oleh anggota.
     *
     * @param newBook buku baru yang akan dipinjam
     */
    public void changeBorrowedBook(Book newBook) {
        this.borrowedBook = newBook;
        System.out.println("Borrowed book updated to: " + newBook.getTitle());
    }
}

/**
 * Kelas {@code Library} merepresentasikan perpustakaan
 * yang memiliki anggota dan alamat.
 */
class Library {
    // ✅ ENCAPSULATION
    private String name;
    private String address;
    private Member member;

    /**
     * Konstruktor untuk membuat objek {@code Library} baru.
     *
     * @param name    nama perpustakaan
     * @param address alamat perpustakaan
     * @param member  anggota perpustakaan
     */
    public Library(String name, String address, Member member) {
        this.name = name;
        this.address = address;
        this.member = member;
    }

    /**
     * Menampilkan detail perpustakaan dan informasi anggotanya.
     */
    public void showLibrary() {
        printLibraryInfo();
        member.showDetails();
    }

    /**
     * Mencetak informasi dasar tentang perpustakaan.
     */
    private void printLibraryInfo() {
        System.out.println("Library Name: " + name);
        System.out.println("Address: " + address);//perbaikan
    }
}
