Berikut contoh **README versi Javadoc** untuk program Java kamu.
Format ini meniru gaya dokumentasi seperti yang dihasilkan oleh **JavaDoc**, jadi cocok kamu taruh di **README.md** proyek di IntelliJ IDEA.

---

# 📖 Library Management System — *Java Encapsulation Demo*

## 📘 Overview

This Java program demonstrates the **Object-Oriented Programming (OOP)** principle of **Encapsulation**, combined with **method extraction** and **simplified conditionals**.
It simulates a simple **Library System** that includes classes for `Book`, `Member`, and `Library`, as well as a `MainApp` class to execute the program.

---

## 🧩 Class Documentation

---

### **Class Book**

Represents a book in the library.
Demonstrates encapsulation, method extraction, and simplified conditionals.

#### **Attributes**

| Modifier  | Type      | Name         | Description                       |
| --------- | --------- | ------------ | --------------------------------- |
| `private` | `String`  | `title`      | The title of the book             |
| `private` | `String`  | `author`     | The author of the book            |
| `private` | `double`  | `price`      | The price of the book             |
| `private` | `boolean` | `isBorrowed` | Indicates if the book is borrowed |

#### **Constructor**

```java
public Book(String title, String author, double price)
```

Creates a new `Book` object with the given parameters.
Initializes `isBorrowed` to `false`.

#### **Methods**

| Modifier  | Return Type | Method                 | Description                                                  |
| --------- | ----------- | ---------------------- | ------------------------------------------------------------ |
| `public`  | `void`      | `borrowBook()`         | Marks the book as borrowed and prints a confirmation message |
| `private` | `void`      | `printBorrowMessage()` | Prints a message when the book is borrowed                   |
| `public`  | `void`      | `printDetails()`       | Displays all details of the book                             |
| `public`  | `String`    | `getTitle()`           | Returns the title of the book                                |
| `public`  | `boolean`   | `getIsBorrowed()`      | Returns `true` if the book is borrowed                       |

---

### **Class Member**

Represents a library member who can borrow a book.

#### **Attributes**

| Modifier  | Type     | Name           | Description                           |
| --------- | -------- | -------------- | ------------------------------------- |
| `private` | `String` | `name`         | Member’s name                         |
| `private` | `int`    | `id`           | Member’s ID number                    |
| `private` | `Book`   | `borrowedBook` | Book currently borrowed by the member |

#### **Constructor**

```java
public Member(String name, int id, Book borrowedBook)
```

Initializes a new `Member` with the provided name, ID, and borrowed book.

#### **Methods**

| Modifier  | Return Type | Method                             | Description                                       |
| --------- | ----------- | ---------------------------------- | ------------------------------------------------- |
| `public`  | `void`      | `showDetails()`                    | Displays member info and borrowed book            |
| `private` | `void`      | `printMemberInfo()`                | Prints basic member details                       |
| `private` | `void`      | `printBorrowedBookInfo()`          | Prints the title of the borrowed book             |
| `public`  | `void`      | `changeBorrowedBook(Book newBook)` | Changes the borrowed book and prints confirmation |

---

### **Class Library**

Represents a library that contains members and books.

#### **Attributes**

| Modifier  | Type     | Name      | Description                        |
| --------- | -------- | --------- | ---------------------------------- |
| `private` | `String` | `name`    | Name of the library                |
| `private` | `String` | `address` | Address of the library             |
| `private` | `Member` | `member`  | Member associated with the library |

#### **Constructor**

```java
public Library(String name, String address, Member member)
```

Creates a `Library` object with name, address, and member details.

#### **Methods**

| Modifier  | Return Type | Method               | Description                                     |
| --------- | ----------- | -------------------- | ----------------------------------------------- |
| `public`  | `void`      | `showLibrary()`      | Displays library information and member details |
| `private` | `void`      | `printLibraryInfo()` | Prints the library’s basic details              |

---

### **Class MainApp**

Main application class that runs the library simulation.

#### **Methods**

```java
public static void main(String[] args)
```

Executes the program by:

1. Creating a `Book`, `Member`, and `Library` object.
2. Displaying the details.
3. Borrowing a book and printing its status.

---

## 🏗️ UML Diagram (Simplified)

```
+------------------+
|      Book        |
+------------------+
| - title:String   |
| - author:String  |
| - price:double   |
| - isBorrowed:boolean |
+------------------+
| + borrowBook()   |
| + printDetails() |
| + getTitle()     |
| + getIsBorrowed()|
+------------------+

        ▲
        |
        |
+------------------+
|     Member       |
+------------------+
| - name:String    |
| - id:int         |
| - borrowedBook:Book |
+------------------+
| + showDetails()  |
| + changeBorrowedBook() |
+------------------+

        ▲
        |
+------------------+
|     Library      |
+------------------+
| - name:String    |
| - address:String |
| - member:Member  |
+------------------+
| + showLibrary()  |
+------------------+

        ▲
        |
+------------------+
|    MainApp       |
+------------------+
| + main(args)     |
+------------------+
```

---

## 💻 Example Output

```
Library Name: Perpustakaan UMM
Address: Tlogomas
Member Name: Andi
ID: 1
Borrowed Book: Pemrograman Java

Pemrograman Java has been borrowed.
Title: Pemrograman Java
Author: Bagti
Price: 120000.0
Borrowed: Yes
```

---

## 🧠 Key Concepts Demonstrated

| Concept                    | Description                                                    |
| -------------------------- | -------------------------------------------------------------- |
| **Encapsulation**          | All attributes are private, accessed via getters and methods   |
| **Composition**            | `Library` contains a `Member`, and `Member` contains a `Book`  |
| **Method Extraction**      | Each logical operation is split into smaller, reusable methods |
| **Simplified Conditional** | Uses ternary operator to simplify boolean printing             |

---

## 👨‍💻 Developer Info

**Name:** Bagti Putra Pratama
**University:** Universitas Muhammadiyah Malang
**Course:** Pemrograman Berorientasi Objek (PBO)
**Topic:** Encapsulation & OOP Implementation

---

