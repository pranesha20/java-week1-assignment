# Java Collections Challenge

**Organization:** WeIntern Pvt Ltd  
**Internship:** Java Development Internship  
**Week:** 1  
**Task:** Task 3 – Java Collections Challenge

## 1. Project Overview

This project demonstrates the practical implementation of Java Collections Framework using three commonly used collection types:

- ArrayList
- HashMap
- Queue

The objective is to understand how Java collections store, manage, retrieve, update, and process data efficiently.

## 2. Objectives

- Understand the Java Collections Framework.
- Learn how to use ArrayList for dynamic data storage.
- Understand HashMap for key-value pair management.
- Implement Queue for First In First Out (FIFO) processing.
- Practice adding, removing, updating, searching, and displaying elements.
- Improve Java programming and problem-solving skills.

## 3. Technologies Used

- **Programming Language:** Java
- **IDE:** VS Code / IntelliJ IDEA / Eclipse
- **JDK:** Java Development Kit
- **Collections:** ArrayList, HashMap, Queue
- **Version Control:** Git and GitHub

## 4. Project Structure

```text
java_collections_challenge/
|
|-- src/
|   |-- ArrayListChallenge.java
|   |-- HashMapChallenge.java
|   |-- QueueChallenge.java
|
|-- README.md
```

## 5. Features Implemented

### A. ArrayList Challenge – Book Management

Uses ArrayList to manage a dynamic list of books.

Features:
- Add new books.
- Remove existing books.
- Update book names.
- Search for books.
- Display all books.

### B. HashMap Challenge – Student Management

Uses HashMap to store student IDs and names as key-value pairs.

Features:
- Add student records.
- Retrieve student details using student ID.
- Update student names.
- Check whether a student ID exists.
- Display all student records.

### C. Queue Challenge – Customer Service Management

Uses Queue to simulate a customer service system following FIFO (First In First Out).

Features:
- Add customers to the queue.
- Serve customers.
- View the next customer.
- Display all waiting customers.

## 6. How to Run the Project

### Step 1: Install Java

Install the Java Development Kit (JDK) on your computer.

Check the Java installation:

```bash
java -version
javac -version
```

### Step 2: Open the Project

Open the `src` folder in VS Code, IntelliJ IDEA, Eclipse, or a terminal.

### Step 3: Compile the Programs

Compile the Java files using:

```bash
javac ArrayListChallenge.java
javac HashMapChallenge.java
javac QueueChallenge.java
```

### Step 4: Execute the Programs

Run the ArrayList program:

```bash
java ArrayListChallenge
```

Run the HashMap program:

```bash
java HashMapChallenge
```

Run the Queue program:

```bash
java QueueChallenge
```

## 7. Sample Output

### ArrayList Challenge

```text
===== BOOK MANAGEMENT =====
1. Add Book
2. Remove Book
3. Update Book
4. Search Book
5. Display Books
6. Exit

Enter your choice: 1
Enter book name: Java Basics
Book added successfully!

Enter your choice: 5
Available Books:
Java Basics
```

### HashMap Challenge

```text
===== STUDENT MANAGEMENT =====
1. Add Student
2. Retrieve Student
3. Update Student
4. Check Student ID
5. Display All Students
6. Exit

Enter your choice: 1
Enter Student ID: 101
Enter Student Name: Anil
Student added successfully!

Enter your choice: 5
Student Records:
ID: 101 | Name: Anil
```

### Queue Challenge

```text
===== CUSTOMER SERVICE QUEUE =====
1. Add Customer
2. Serve Customer
3. View Next Customer
4. Display Queue
5. Exit

Enter your choice: 1
Enter Customer Name: Customer1
Customer added to queue!

Enter your choice: 3
Next Customer: Customer1

Enter your choice: 2
Serving Customer: Customer1
```

## 8. Java Collections Concepts Used

| Collection | Purpose |
|---|---|
| ArrayList | Stores a dynamic list of books |
| HashMap | Stores student IDs and names |
| Queue | Processes customers in FIFO order |

### Important Methods

- `add()` – Adds an element.
- `remove()` – Removes an element.
- `set()` – Updates an ArrayList element.
- `contains()` – Searches for an element.
- `put()` – Inserts or updates a HashMap entry.
- `get()` – Retrieves a value.
- `containsKey()` – Checks whether a key exists.
- `poll()` – Removes and returns the front queue element.
- `peek()` – Returns the front element without removing it.

## 9. Learning Outcomes

Through this assignment, I learned:

- How to implement ArrayList, HashMap, and Queue in Java.
- How to perform CRUD operations using collections.
- How to retrieve and update stored information.
- How FIFO processing works in real-world applications.
- How to create menu-driven console applications.
- How to organize Java programs into separate files.

## 10. Conclusion

This project helped strengthen my understanding of the Java Collections Framework through practical implementation.

By developing Book Management, Student Management, and Customer Service applications, I gained hands-on experience with ArrayList, HashMap, and Queue.

**Submitted as part of the Week 1 Java Development Internship assignment at WeIntern Pvt Ltd.**
