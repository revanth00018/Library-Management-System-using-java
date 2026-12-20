# 📚 Library-Management-System-using-java

A simple Library Management System built using Java to manage book records and perform basic library operations.

## About the Project

I created this project using Java as a way to practise OOP concepts and understand how they can be used in a real application.

The main idea behind this project is to make basic book management easier. Instead of maintaining book details manually, users can perform different operations through a menu-driven program.

You can add books, search for them, issue and return books, remove records, and sort the book list. I have also used file handling so that the book details are saved and can be accessed again when the program is started.

## What Can You Do With This Project?

Here are the operations currently available in the program:

- **Add Book** – Enter a book's ID, title, and author.
- **Display All Books** – View all books along with their availability status.
- **Search by ID** – Find a book using its ID.
- **Search by Title** – Search for a book using its title.
- **Search by Author** – Find books based on the author's name.
- **Issue Book** – Issue a book if it is available.
- **Return Book** – Return a previously issued book.
- **Remove Book** – Remove a book from the records.
- **Sort by Title** – Arrange books alphabetically.
- **Sort by ID** – Arrange books based on their ID.
- **Save Books** – Store book details in a file.

## Technologies Used

- Java
- ArrayList
- OOP Concepts
- Collections Framework
- File Handling
- Object Serialization
- Scanner Class

## Project Structure

```text
Library-Management-System/
│
├── LibraryManagementSystem.java
├── README.md
└── books.dat  (created automatically)
```

## OOP Concepts Used

One of the main reasons I worked on this project was to practise Object-Oriented Programming.

Here is how I used it in the project:

**1. Classes and Objects**

I divided the program into three classes:

- `Book` – Handles individual book details.
- `Library` – Contains the operations related to managing books.
- `LibraryManagementSystem` – Handles the main method and user menu.

**2. Encapsulation**

Book details are declared using private variables. I used getter methods and public methods to access and update the required information.

**3. Constructors**

A constructor is used to initialize the details whenever a new Book object is created.

**4. ArrayList**

I used an ArrayList to store multiple Book objects and manage the book records.

## How to Run

Make sure Java JDK is installed on your system before running the program.

**Step 1: Clone the repository**

```bash
git clone YOUR_REPOSITORY_URL
```

**Step 2: Open the project folder**

```bash
cd Library-Management-System
```

**Step 3: Compile the program**

```bash
javac LibraryManagementSystem.java
```

**Step 4: Run the program**

```bash
java LibraryManagementSystem
```

## Sample Output

When you run the program, you will get a menu like this:

```text
==========================================
       LIBRARY MANAGEMENT SYSTEM
==========================================

1. Add Book
2. Display All Books
3. Search Book by ID
4. Search Book by Title
5. Search Book by Author
6. Issue Book
7. Return Book
8. Remove Book
9. Sort Books by Title
10. Sort Books by ID
11. Save Books
0. Exit

Enter your choice:
```

**Adding a book:**

```text
Enter Book ID: 101
Enter Book Title: Java Programming
Enter Author Name: James Gosling

Book added successfully!
```

**Displaying books:**

```text
ID       TITLE                     AUTHOR               STATUS
101      Java Programming          James Gosling        Available
```

*The output may vary depending on the details entered by the user.*

## What I Learned

While building this project, I got a better understanding of how Java works when different concepts are used together.

Some things I practised include:

- Working with classes and objects.
- Using encapsulation in a practical program.
- Managing multiple objects using ArrayList.
- Adding, searching, updating, and removing records.
- Sorting objects using the Collections Framework.
- Saving and loading data using file handling.
- Understanding serialization and deserialization.

## What's Next?

There are a few things I would like to add to this project in the future:

- A simple graphical interface using Java Swing.
- MySQL database connectivity.
- Better input validation and exception handling.
- Separate login options for users and administrators.

## About Me

**Revanth Nerella**

B.Tech – Computer Science and Engineering

I enjoy learning programming by building projects and trying out the concepts I learn.

Thanks for taking the time to check out my project!
