// ╔══════════════════════════════════════════════════════════════════════════╗
// ║         WELCOME TO THE SCHOOL LIBRARY                                   ║
// ║         A story about Data Structures & Algorithms                      ║
// ║                                                                          ║
// ║  For students who are brand new to programming.                          ║
// ║                                                                          ║
// ║  We will run a small school library.                                     ║
// ║  Every problem the librarian faces teaches us one data structure.        ║
// ║                                                                          ║
// ║  WHAT IS A DATA STRUCTURE?                                               ║
// ║    A way to ORGANISE information so we can use it efficiently.           ║
// ║    Like how a library organises books — not in a random pile,            ║
// ║    but in shelves, sorted by subject, with a catalogue.                  ║
// ║                                                                          ║
// ║  WHAT IS AN ALGORITHM?                                                   ║
// ║    A step-by-step set of instructions to solve a problem.                ║
// ║    Like a recipe. Follow the steps → get the result.                     ║
// ║                                                                          ║
// ║  HOW TO READ THIS FILE:                                                  ║
// ║    Lines starting with // are COMMENTS — notes for humans, not code.    ║
// ║    Read every comment. They explain everything.                          ║
// ║                                                                          ║
// ╚══════════════════════════════════════════════════════════════════════════╝

// These lines bring in tools Java provides.
// Like taking scissors, ruler, and glue from a supply cupboard.
import java.util.*;      // gives us ArrayList, HashMap, PriorityQueue, LinkedList
import java.util.stream.*; // gives us stream operations (like filter, sort, map)

// ─────────────────────────────────────────────────────────────────────────────
//  Every Java program lives inside a "class".
//  Think of a class as a container — like a folder that holds everything.
//  The name of this class MUST match the filename: LibraryDSA.java
// ─────────────────────────────────────────────────────────────────────────────
public class LibraryDSA {

    // ══════════════════════════════════════════════════════════════════════
    //
    //  CHAPTER 1: WHAT IS A BOOK?
    //
    //  Before we can organise books, we need to describe what a book IS.
    //  In Java, we use a "class" to describe a thing.
    //  A class is like a FORM with blank fields.
    //  Filling in the form creates one specific book.
    //
    // ══════════════════════════════════════════════════════════════════════

    // "static" here means this Book blueprint belongs to the whole program.
    // "class Book" defines what every book looks like.
    static class Book {

        // These are the FIELDS — the blank spaces on our form.
        // Each field stores one piece of information about a book.
        String  id;          // a unique code, e.g. "B001"
        String  title;       // the book's title
        String  author;      // who wrote it
        String  subject;     // which subject it belongs to
        int     totalCopies; // how many copies the library owns
        int     available;   // how many copies are currently on the shelf
        boolean isAvailable; // true = at least one copy on shelf

        // ─────────────────────────────────────────────────────────────────
        //  A CONSTRUCTOR — the "filling-in-the-form" step.
        //  When we write:  new Book("B001", "The Alchemist", ...)
        //  Java runs this constructor and fills in all the fields.
        // ─────────────────────────────────────────────────────────────────
        Book(String id, String title, String author,
             String subject, int totalCopies) {
            // "this.id" means "this book's id field"
            this.id           = id;
            this.title        = title;
            this.author       = author;
            this.subject      = subject;
            this.totalCopies  = totalCopies;
            this.available    = totalCopies; // starts with all copies available
            this.isAvailable  = totalCopies > 0;
        }

        // ─────────────────────────────────────────────────────────────────
        //  toString() — how to display a book when printed.
        //  Java calls this automatically when you print a Book object.
        //  @Override means we are replacing the default Java version.
        // ─────────────────────────────────────────────────────────────────
        @Override
        public String toString() {
            String status = available > 0
                ? "  [" + available + " on shelf]"
                : "  [ALL BORROWED]";
            // String.format creates a formatted string.
            // %-30s = left-aligned string in 30 characters
            // %d    = integer
            return String.format("  %-6s | %-30s | %-18s | %-12s |%s",
                id, title, author, subject, status);
        }
    }

    // ══════════════════════════════════════════════════════════════════════
    //
    //  CHAPTER 2: WHAT IS A STUDENT?
    //
    //  Just like Book, we define what a Student looks like.
    //
    // ══════════════════════════════════════════════════════════════════════

    static class Student {
        String id;          // e.g. "S001"
        String name;
        String grade;       // e.g. "Grade 9"
        List<String> borrowedBookIds; // which books this student currently has

        Student(String id, String name, String grade) {
            this.id             = id;
            this.name           = name;
            this.grade          = grade;
            this.borrowedBookIds = new ArrayList<>(); // starts empty — no books yet
        }

        @Override
        public String toString() {
            return String.format("  %-6s | %-15s | %-8s | Books borrowed: %d",
                id, name, grade, borrowedBookIds.size());
        }
    }

    // ══════════════════════════════════════════════════════════════════════
    //
    //  CHAPTER 3: THE WAITING LIST
    //  (A person waiting to borrow a specific book)
    //
    // ══════════════════════════════════════════════════════════════════════

    static class WaitingRequest {
        String studentId;
        String studentName;
        String bookId;
        String bookTitle;
        boolean isTeacher; // teachers get priority

        WaitingRequest(String studentId, String studentName,
                       String bookId, String bookTitle, boolean isTeacher) {
            this.studentId   = studentId;
            this.studentName = studentName;
            this.bookId      = bookId;
            this.bookTitle   = bookTitle;
            this.isTeacher   = isTeacher;
        }

        @Override
        public String toString() {
            return String.format("  %-10s waiting for %-30s %s",
                studentName, bookTitle,
                isTeacher ? "[TEACHER — priority]" : "");
        }
    }

    // ══════════════════════════════════════════════════════════════════════
    //
    //  CHAPTER 4: DATA STRUCTURE 1 — THE ARRAY (ArrayList)
    //
    //  STORY: The librarian has a pile of books.
    //  She puts them in a ROW on a shelf, numbered 1, 2, 3, 4...
    //  She can find book number 7 instantly by counting to slot 7.
    //  But if she wants to find "The Alchemist", she must read every label.
    //
    //  WHAT IS AN ARRAYLIST?
    //    A list that can GROW and SHRINK as you add/remove items.
    //    Items are stored in ORDER (position 0, 1, 2, 3...).
    //    Get item at position 3 → instant (O(1)).
    //    Find a specific item  → must check each one (O(n)).
    //    Add to end            → instant (O(1)).
    //
    //  REAL WORLD EQUIVALENT:
    //    A numbered row of shelves in a library.
    //    A shopping list where order matters.
    //    The history of pages you visited in a browser.
    //
    // ══════════════════════════════════════════════════════════════════════

    // This is our ArrayList — a growing list of all books in the library.
    // Think of it as the full shelf — every book the library owns.
    static ArrayList<Book> bookShelf = new ArrayList<>();

    // ADD a book to the shelf
    static void addBook(Book book) {
        bookShelf.add(book);  // add to the END of the list — fast: O(1)
    }

    // SHOW all books on the shelf
    static void showAllBooks() {
        System.out.println("\n  ID     | Title                          | Author             | Subject      | Status");
        System.out.println("  " + "─".repeat(95));
        for (Book b : bookShelf) {  // loop through every book
            System.out.println(b);  // calls b.toString() automatically
        }
        System.out.println("  " + "─".repeat(95));
        System.out.println("  Total books on shelf: " + bookShelf.size());
    }

    // FIND a book by searching through the list one by one.
    // This is called LINEAR SEARCH — we check each item in order.
    // If the library has 1000 books, we might check all 1000.
    // This is O(n) — n steps for n books.
    static Book linearSearch(String titleToFind) {
        System.out.println("\n  Searching for: \"" + titleToFind + "\" ...");
        int stepsChecked = 0;

        for (Book book : bookShelf) {            // go through each book
            stepsChecked++;                       // count each check
            if (book.title.equalsIgnoreCase(titleToFind)) {
                System.out.println("  Found after checking " + stepsChecked +
                    " book(s) out of " + bookShelf.size() + " total.");
                return book;
            }
        }
        System.out.println("  Not found. Checked " + stepsChecked + " books.");
        return null; // null means "nothing found"
    }

    // ══════════════════════════════════════════════════════════════════════
    //
    //  CHAPTER 5: DATA STRUCTURE 2 — THE HASH MAP
    //
    //  STORY: The librarian realises linear search is slow.
    //  So she creates a CATALOGUE CARD BOX.
    //  Each card has the book's ID written on the front.
    //  The cards are arranged so that ID "B007" → goes directly to drawer 7.
    //  No searching. No checking other books.
    //  Instant access to any book by its ID.
    //
    //  WHAT IS A HASHMAP?
    //    A structure that maps a KEY to a VALUE.
    //    Key   = something unique (book ID, student ID)
    //    Value = the full object (the Book, the Student)
    //
    //    HOW IT WORKS INSIDE:
    //      A "hash function" converts the key (e.g. "B007") into a number.
    //      That number points to a memory location.
    //      Java jumps directly to that location — no searching needed.
    //      This is called O(1) — ONE step, no matter how many books.
    //
    //  REAL WORLD EQUIVALENT:
    //    A filing cabinet where the label tells you exactly which drawer.
    //    A phone book (if you know the person's name → find their number).
    //    A dictionary (look up a word → get its definition directly).
    //
    // ══════════════════════════════════════════════════════════════════════

    // HashMap<String, Book>   means:   key=String (bookId),  value=Book object
    // HashMap<String, Student> means:  key=String (studentId), value=Student object
    static HashMap<String, Book>    bookCatalogue   = new HashMap<>();
    static HashMap<String, Student> studentRegister = new HashMap<>();

    // Register a book in the catalogue — O(1)
    static void catalogueBook(Book book) {
        bookCatalogue.put(book.id, book);  // put(key, value) — O(1)
    }

    // Register a student — O(1)
    static void registerStudent(Student student) {
        studentRegister.put(student.id, student);  // O(1)
    }

    // Find a book by ID — O(1) — no searching, direct jump
    static Book findBookById(String bookId) {
        return bookCatalogue.get(bookId);  // get(key) → value directly: O(1)
    }

    // Find a student by ID — O(1)
    static Student findStudentById(String studentId) {
        return studentRegister.get(studentId);  // O(1)
    }

    // ══════════════════════════════════════════════════════════════════════
    //
    //  CHAPTER 6: ALGORITHM 1 — BINARY SEARCH
    //
    //  STORY: The librarian sorts the bookshelf alphabetically by title.
    //  Now she can use a smarter search strategy:
    //  Open the catalogue to the MIDDLE. Is the book before or after?
    //  Throw away the half that can't contain it. Repeat.
    //  With 1000 books: at most 10 steps. (Compare: linear = up to 1000 steps!)
    //
    //  HOW BINARY SEARCH WORKS:
    //    1. Look at the item in the MIDDLE of the sorted list.
    //    2. Is our target BEFORE or AFTER the middle?
    //    3. Throw away the half where it cannot be.
    //    4. Repeat with the remaining half.
    //    5. Stop when found — or when nothing is left.
    //
    //    This requires the list to be SORTED first.
    //    Cost: O(log n) — for 1 million books, only ~20 steps needed!
    //
    //  REAL WORLD EQUIVALENT:
    //    Finding a name in a phone book (open to middle, go left or right).
    //    Guessing a number 1-100 (ask "higher or lower?" each time).
    //    Finding a word in a printed dictionary.
    //
    // ══════════════════════════════════════════════════════════════════════

    // First, sort the bookshelf alphabetically by title.
    // We need sorted data before binary search will work.
    static ArrayList<Book> getSortedByTitle() {
        ArrayList<Book> sorted = new ArrayList<>(bookShelf); // make a copy
        // .sort() with a Comparator — tells Java HOW to compare two books
        // Comparator.comparing(b -> b.title) = compare by title alphabetically
        sorted.sort(Comparator.comparing(b -> b.title));
        return sorted;
    }

    // Binary search for a book by title.
    // The list MUST be sorted before calling this.
    static Book binarySearch(ArrayList<Book> sortedBooks, String targetTitle) {
        int low  = 0;                        // start of our search window
        int high = sortedBooks.size() - 1;   // end of our search window
        int step = 0;                        // count how many steps we take

        System.out.println("\n  [Binary Search] Looking for: \"" + targetTitle + "\"");
        System.out.println("  Books to search: " + sortedBooks.size());

        while (low <= high) {   // while there is still a window to search
            step++;
            int mid = (low + high) / 2;     // find the MIDDLE position
            Book midBook = sortedBooks.get(mid);

            // Show the student what we're checking at each step
            System.out.printf(
                "  Step %d: Checking position %d → \"%s\"%n",
                step, mid + 1, midBook.title
            );

            // compareToIgnoreCase compares two strings alphabetically.
            // Returns 0 if equal, negative if target comes BEFORE, positive if AFTER.
            int comparison = targetTitle.compareToIgnoreCase(midBook.title);

            if (comparison == 0) {
                // Found it!
                System.out.println("  ✓ Found in " + step + " step(s)! " +
                    "Linear search could take up to " + sortedBooks.size() + " steps.");
                return midBook;
            } else if (comparison > 0) {
                // Target comes AFTER mid → search the RIGHT half
                System.out.println("    → \"" + targetTitle + "\" comes after \"" +
                    midBook.title + "\" — searching right half.");
                low = mid + 1;
            } else {
                // Target comes BEFORE mid → search the LEFT half
                System.out.println("    → \"" + targetTitle + "\" comes before \"" +
                    midBook.title + "\" — searching left half.");
                high = mid - 1;
            }
        }

        System.out.println("  ✗ Not found in " + step + " step(s).");
        return null;
    }

    // ══════════════════════════════════════════════════════════════════════
    //
    //  CHAPTER 7: DATA STRUCTURE 3 — THE QUEUE (Borrowing Desk)
    //
    //  STORY: It is break time. Students queue up at the borrowing desk.
    //  The rule: FIRST come, FIRST served.
    //  The first student in line is served first. Fair and simple.
    //  New students join at the BACK. Service happens at the FRONT.
    //
    //  WHAT IS A QUEUE?
    //    First In, First Out — FIFO.
    //    Join at the BACK (enqueue).
    //    Leave from the FRONT (dequeue).
    //    Peek at who is first without removing them.
    //
    //    Cost: O(1) for joining and leaving — always instant.
    //
    //  REAL WORLD EQUIVALENT:
    //    A queue at a bus stop.
    //    A checkout line at a supermarket.
    //    Print jobs waiting for the printer.
    //    Customers waiting to speak to a call centre.
    //
    // ══════════════════════════════════════════════════════════════════════

    // LinkedList implements a Queue in Java.
    // Queue<String> = a queue of student IDs waiting to borrow
    static Queue<String> borrowingQueue = new LinkedList<>();

    // A student joins the queue
    static void joinBorrowingQueue(String studentId) {
        String name = findStudentById(studentId) != null
            ? findStudentById(studentId).name
            : studentId;
        borrowingQueue.offer(studentId); // offer = join at the BACK — O(1)
        System.out.println("  " + name + " joins the borrowing queue. " +
            "Position: " + borrowingQueue.size());
    }

    // Serve the next student in the queue
    static String serveNextStudent() {
        if (borrowingQueue.isEmpty()) {
            System.out.println("  Queue is empty — no one waiting.");
            return null;
        }
        String studentId = borrowingQueue.poll(); // poll = take from FRONT — O(1)
        Student student  = findStudentById(studentId);
        if (student != null) {
            System.out.println("  Serving: " + student.name +
                " (was waiting " + borrowingQueue.size() +
                " more still in queue)");
        }
        return studentId;
    }

    static void showQueue() {
        System.out.println("  Students in queue: " + borrowingQueue.size());
        int position = 1;
        for (String id : borrowingQueue) {
            Student s = findStudentById(id);
            System.out.println("    Position " + position + ": " +
                (s != null ? s.name : id));
            position++;
        }
    }

    // ══════════════════════════════════════════════════════════════════════
    //
    //  CHAPTER 8: DATA STRUCTURE 4 — THE PRIORITY QUEUE
    //             (Teachers Skip the Queue)
    //
    //  STORY: The headteacher says: "Teachers must be served before students,
    //  even if they arrived later."
    //  Now we need a SMARTER queue — one that sorts by priority.
    //  This is called a PRIORITY QUEUE.
    //
    //  WHAT IS A PRIORITY QUEUE?
    //    Like a queue, but items have a PRIORITY level.
    //    Higher-priority items are served first, regardless of arrival order.
    //    Inside it uses a data structure called a HEAP (a special tree).
    //
    //    Add item:          O(log n) — slightly slower than a regular queue
    //    Get highest priority: O(1)  — always instant
    //    Remove highest:    O(log n) — very fast
    //
    //  REAL WORLD EQUIVALENT:
    //    A hospital emergency room — most critical patient seen first.
    //    An airport — business class boards before economy.
    //    A computer CPU — urgent tasks scheduled before routine ones.
    //
    // ══════════════════════════════════════════════════════════════════════

    // PriorityQueue with a custom comparator (the priority rule).
    // Teachers get priority 0 (lower number = higher priority).
    // Students get priority 1.
    // Within the same priority, first arrival is served first.
    static PriorityQueue<WaitingRequest> waitingList = new PriorityQueue<>(
        Comparator
            .comparingInt((WaitingRequest r) -> r.isTeacher ? 0 : 1) // teacher first
    );

    static void addToWaitingList(WaitingRequest request) {
        waitingList.offer(request); // O(log n) — heap insert
        System.out.printf("  Added to waiting list: %-12s for \"%-20s\" %s%n",
            request.studentName, request.bookTitle,
            request.isTeacher ? "[TEACHER]" : "");
    }

    static WaitingRequest serveNextWaiting() {
        if (waitingList.isEmpty()) return null;
        return waitingList.poll(); // O(log n) — always gives highest priority
    }

    static void showWaitingList() {
        if (waitingList.isEmpty()) {
            System.out.println("  Waiting list is empty.");
            return;
        }
        System.out.println("  Current waiting list (priority order):");
        // Copy to a sorted list so we can display without destroying the queue
        List<WaitingRequest> preview = new ArrayList<>(waitingList);
        preview.sort(Comparator.comparingInt(r -> r.isTeacher ? 0 : 1));
        int position = 1;
        for (WaitingRequest r : preview) {
            System.out.printf("    %d. %s%n", position++, r);
        }
    }

    // ══════════════════════════════════════════════════════════════════════
    //
    //  CHAPTER 9: ALGORITHM 2 — BUBBLE SORT
    //
    //  STORY: The librarian wants to display the most popular books first
    //  (sorted by how many times they have been borrowed).
    //  She uses bubble sort — a simple sorting method easy to understand.
    //
    //  HOW BUBBLE SORT WORKS:
    //    Look at the FIRST two items. If the first is bigger, swap them.
    //    Move to the next pair. Swap if needed.
    //    After one full pass, the LARGEST item has "bubbled" to the end.
    //    Repeat until no swaps happen — the list is sorted!
    //
    //  Why is it called "bubble sort"?
    //    Larger numbers bubble up to the top, like bubbles in water.
    //
    //  Cost: O(n²) — slow for large lists, but very easy to understand.
    //
    //  REAL WORLD EQUIVALENT:
    //    Sorting a hand of playing cards by comparing adjacent cards.
    //    A teacher sorting test papers by grade, comparing two at a time.
    //
    // ══════════════════════════════════════════════════════════════════════

    // Track how many times each book has been borrowed
    static HashMap<String, Integer> borrowCount = new HashMap<>();

    static void recordBorrow(String bookId) {
        // getOrDefault: if key exists, get its value; if not, use 0
        int current = borrowCount.getOrDefault(bookId, 0);
        borrowCount.put(bookId, current + 1); // increment the count
    }

    // Sort books by borrow count using Bubble Sort
    // Returns a new list — does not change the original shelf
    static ArrayList<Book> bubbleSortByPopularity() {
        ArrayList<Book> sorted = new ArrayList<>(bookShelf); // copy of shelf
        int n = sorted.size();
        int totalSwaps = 0;
        int totalComparisons = 0;

        System.out.println("\n  [Bubble Sort] Sorting " + n + " books by popularity...");

        // Outer loop: we need up to n-1 passes
        for (int pass = 1; pass <= n - 1; pass++) {
            boolean swappedThisPass = false; // did we swap anything this pass?

            // Inner loop: compare each adjacent pair
            for (int i = 0; i < n - pass; i++) {
                totalComparisons++;

                Book bookA = sorted.get(i);
                Book bookB = sorted.get(i + 1);

                int countA = borrowCount.getOrDefault(bookA.id, 0);
                int countB = borrowCount.getOrDefault(bookB.id, 0);

                // If bookA has FEWER borrows than bookB, swap them
                // (we want highest borrows first — descending order)
                if (countA < countB) {
                    // SWAP: exchange the two items
                    sorted.set(i,     bookB); // put bookB at position i
                    sorted.set(i + 1, bookA); // put bookA at position i+1
                    swappedThisPass = true;
                    totalSwaps++;
                }
            }

            System.out.printf(
                "  Pass %d complete. Swaps this pass: %d. " +
                "Most popular so far: \"%s\" (%d borrows)%n",
                pass, totalSwaps,
                sorted.get(0).title,
                borrowCount.getOrDefault(sorted.get(0).id, 0)
            );

            // If nothing was swapped this pass, the list is already sorted
            if (!swappedThisPass) {
                System.out.println("  No swaps needed — list is sorted early!");
                break;
            }
        }

        System.out.println("  Total comparisons: " + totalComparisons +
            " | Total swaps: " + totalSwaps);
        return sorted;
    }

    // ══════════════════════════════════════════════════════════════════════
    //
    //  CHAPTER 10: ALGORITHM 3 — MERGE SORT (The Faster Sorter)
    //
    //  STORY: The librarian needs to sort ALL 500 books by title.
    //  Bubble sort would take too long (500² = 250,000 comparisons!).
    //  She uses merge sort — a smarter "divide and conquer" approach.
    //
    //  HOW MERGE SORT WORKS:
    //    1. SPLIT the list in half:   [D, A, C, B] → [D, A] and [C, B]
    //    2. Sort each half:           → [A, D] and [B, C]
    //    3. MERGE the sorted halves:  → [A, B, C, D]
    //
    //    It keeps splitting until each piece has 1 item (already sorted),
    //    then merges them back together in sorted order.
    //
    //  Cost: O(n log n) — MUCH faster than bubble sort's O(n²).
    //    For 500 books:
    //      Bubble sort:  250,000 comparisons
    //      Merge sort:   ~4,500 comparisons
    //
    //  REAL WORLD EQUIVALENT:
    //    Two people each sorting half a pile of exams, then combining.
    //    Splitting a deck of cards in half, sorting each, then merging.
    //
    // ══════════════════════════════════════════════════════════════════════

    // Main merge sort function — called with the full list
    static void mergeSort(ArrayList<Book> list, int left, int right) {
        // BASE CASE: a list of 0 or 1 items is already sorted. Stop here.
        if (left >= right) return;

        int mid = (left + right) / 2; // find the midpoint

        mergeSort(list, left, mid);       // sort the LEFT half (recursive call)
        mergeSort(list, mid + 1, right);  // sort the RIGHT half (recursive call)
        mergeByTitle(list, left, mid, right); // merge both sorted halves
    }

    // The MERGE step — combines two sorted halves into one sorted sequence
    static void mergeByTitle(ArrayList<Book> list, int left, int mid, int right) {
        // Copy both halves into temporary lists
        ArrayList<Book> leftHalf  = new ArrayList<>(list.subList(left, mid + 1));
        ArrayList<Book> rightHalf = new ArrayList<>(list.subList(mid + 1, right + 1));

        int i = 0, j = 0, k = left;

        // Compare the front of each half. Take the alphabetically earlier one.
        while (i < leftHalf.size() && j < rightHalf.size()) {
            String titleA = leftHalf.get(i).title;
            String titleB = rightHalf.get(j).title;

            if (titleA.compareToIgnoreCase(titleB) <= 0) {
                list.set(k, leftHalf.get(i));  // left title comes first
                i++;
            } else {
                list.set(k, rightHalf.get(j)); // right title comes first
                j++;
            }
            k++;
        }

        // Copy any leftover items
        while (i < leftHalf.size())  { list.set(k, leftHalf.get(i++));  k++; }
        while (j < rightHalf.size()) { list.set(k, rightHalf.get(j++)); k++; }
    }

    // ══════════════════════════════════════════════════════════════════════
    //
    //  CHAPTER 11: THE BORROW AND RETURN SYSTEM
    //  This uses MULTIPLE data structures together — just like real programs.
    //
    // ══════════════════════════════════════════════════════════════════════

    // A student borrows a book
    static boolean borrowBook(String studentId, String bookId) {
        Student student = findStudentById(studentId); // O(1) — HashMap
        Book    book    = findBookById(bookId);        // O(1) — HashMap

        // Check if both exist
        if (student == null) {
            System.out.println("  ✗ Student " + studentId + " not found.");
            return false;
        }
        if (book == null) {
            System.out.println("  ✗ Book " + bookId + " not found in catalogue.");
            return false;
        }

        // Check if a copy is available
        if (book.available <= 0) {
            System.out.println("  ✗ Sorry! All copies of \"" + book.title +
                "\" are currently borrowed.");
            System.out.println("    " + student.name +
                " has been added to the waiting list.");
            addToWaitingList(new WaitingRequest(
                studentId, student.name,
                bookId, book.title,
                false // regular student, not a teacher
            ));
            return false;
        }

        // Process the borrow
        book.available--;                        // one fewer copy on shelf
        book.isAvailable = book.available > 0;  // update availability flag
        student.borrowedBookIds.add(bookId);     // add to student's list
        recordBorrow(bookId);                    // count this borrow

        System.out.printf(
            "  ✓ %-15s borrowed \"%-28s\" | Copies remaining: %d%n",
            student.name, book.title, book.available
        );
        return true;
    }

    // A student returns a book
    static void returnBook(String studentId, String bookId) {
        Student student = findStudentById(studentId); // O(1)
        Book    book    = findBookById(bookId);         // O(1)

        if (student == null || book == null) {
            System.out.println("  ✗ Return failed — student or book not found.");
            return;
        }

        // Remove book from student's list
        student.borrowedBookIds.remove(bookId);

        // Put copy back on shelf
        book.available++;
        book.isAvailable = true;

        System.out.printf(
            "  ✓ %-15s returned \"%-28s\" | Copies now: %d%n",
            student.name, book.title, book.available
        );

        // Check if anyone is waiting for this book
        // Look through the waiting list for this specific book
        Optional<WaitingRequest> nextWaiter = waitingList.stream()
            .filter(r -> r.bookId.equals(bookId))
            .findFirst();

        if (nextWaiter.isPresent()) {
            WaitingRequest request = nextWaiter.get();
            waitingList.remove(request); // remove from waiting list
            System.out.println("  → Notifying " + request.studentName +
                ": \"" + book.title + "\" is now available for you!");
        }
    }

    // ══════════════════════════════════════════════════════════════════════
    //
    //  CHAPTER 12: REPORTING WITH DATA STRUCTURES
    //
    //  Group books by subject — like a filing system.
    //  This uses HashMap to collect books under each subject.
    //
    // ══════════════════════════════════════════════════════════════════════

    static void showBooksBySubject() {
        System.out.println("\n  Grouping all books by subject...");

        // HashMap: key = subject name, value = list of books in that subject
        HashMap<String, ArrayList<Book>> bySubject = new HashMap<>();

        // One pass through all books — O(n)
        for (Book book : bookShelf) {
            // If this subject is new, create a new empty list for it
            if (!bySubject.containsKey(book.subject)) {
                bySubject.put(book.subject, new ArrayList<>());
            }
            // Add this book to the right subject's list
            bySubject.get(book.subject).add(book);
        }

        // Print each subject group
        for (String subject : bySubject.keySet()) {
            System.out.println("\n  ── " + subject.toUpperCase() + " ──");
            for (Book b : bySubject.get(subject)) {
                System.out.printf("    %-6s %-30s [%d/%d copies available]%n",
                    b.id, b.title, b.available, b.totalCopies);
            }
        }
    }

    static void showPopularityChart() {
        System.out.println("\n  Books ranked by times borrowed:");
        System.out.println("  " + "─".repeat(55));

        bookShelf.stream()
            // sort by borrow count, highest first
            .sorted((a, b) -> borrowCount.getOrDefault(b.id, 0)
                            - borrowCount.getOrDefault(a.id, 0))
            .limit(10) // top 10 only
            .forEach(book -> {
                int count  = borrowCount.getOrDefault(book.id, 0);
                // Build a bar chart using repeated characters
                String bar = "█".repeat(Math.max(1, count));
                System.out.printf("  %-28s | %s %d%n",
                    book.title, bar, count);
            });
    }

    // ══════════════════════════════════════════════════════════════════════
    //
    //  CHAPTER 13: STACK — The Undo Feature
    //
    //  STORY: The librarian accidentally marks a book as returned.
    //  She wants to UNDO that action.
    //  A STACK is perfect for undo — last action done = first to undo.
    //
    //  WHAT IS A STACK?
    //    Last In, First Out — LIFO.
    //    Think of a stack of plates. You always take from the TOP.
    //    Add to top (push):   O(1)
    //    Remove from top (pop): O(1)
    //    Peek at top (peek):  O(1)
    //
    //  REAL WORLD EQUIVALENT:
    //    Ctrl+Z (undo) in any program.
    //    A pile of plates in a cafeteria.
    //    Browser back button — last page visited is first to go back to.
    //    Plates stacked in a cafeteria — take from the top.
    //
    // ══════════════════════════════════════════════════════════════════════

    // ArrayDeque used as a Stack — "Deque" = Double-Ended Queue
    // Used as a stack: push to top, pop from top.
    static Deque<String> actionStack = new ArrayDeque<>();

    static void pushAction(String action) {
        actionStack.push(action);  // push to TOP of stack — O(1)
        System.out.println("  [Action recorded]: " + action);
    }

    static void undoLastAction() {
        if (actionStack.isEmpty()) {
            System.out.println("  Nothing to undo.");
            return;
        }
        String undone = actionStack.pop(); // pop from TOP — O(1)
        System.out.println("  [UNDO]: " + undone);
        System.out.println("  Action reversed successfully.");
    }

    static void showActionHistory() {
        System.out.println("  Recent actions (most recent first):");
        int step = 1;
        for (String action : actionStack) {
            System.out.println("    " + step + ". " + action);
            step++;
        }
    }

    // ══════════════════════════════════════════════════════════════════════
    //
    //  MAIN — The Story Begins Here
    //
    //  Java ALWAYS starts running from the main() method.
    //  Think of it as "Chapter 1" of the story — everything else is called
    //  from here.
    //
    //  "public"  = anyone can call this method
    //  "static"  = belongs to the class, not to an object
    //  "void"    = this method does not return a value
    //  "main"    = the special name Java looks for to start the program
    //  "String[] args" = a list of arguments you can pass when running
    //                     (we don't use them here)
    //
    // ══════════════════════════════════════════════════════════════════════

    public static void main(String[] args) {

        // ── WELCOME ─────────────────────────────────────────────────────
        banner("WELCOME TO THE SCHOOL LIBRARY", '═');
        System.out.println();
        System.out.println("  Today we will run a school library.");
        System.out.println("  Every problem we face teaches one data structure or algorithm.");
        System.out.println("  Watch what happens at each step.");
        System.out.println();

        pause();

        // ════════════════════════════════════════════════════════════════
        //  PART 1: ADDING BOOKS — ArrayList
        // ════════════════════════════════════════════════════════════════
        banner("PART 1 — The Bookshelf  (Data Structure: ArrayList)", '─');
        System.out.println();
        System.out.println("  CONCEPT: ArrayList — a growing list that holds items in order.");
        System.out.println("  Adding a book to the end: O(1) — always instant.");
        System.out.println("  Finding a specific book by checking each one: O(n) — slow for large lists.");
        System.out.println();

        // Create books (like filling in forms — calling the constructor)
        Book b1  = new Book("B001", "The Alchemist",          "Paulo Coelho",   "Fiction",   3);
        Book b2  = new Book("B002", "A Brief History of Time", "Stephen Hawking","Science",   2);
        Book b3  = new Book("B003", "To Kill a Mockingbird",  "Harper Lee",     "Fiction",   4);
        Book b4  = new Book("B004", "Thinking Fast and Slow", "Daniel Kahneman","Psychology",2);
        Book b5  = new Book("B005", "Sapiens",                "Yuval Harari",   "History",   3);
        Book b6  = new Book("B006", "The Great Gatsby",       "F. Scott Fitzgerald","Fiction",3);
        Book b7  = new Book("B007", "Cosmos",                 "Carl Sagan",     "Science",   2);
        Book b8  = new Book("B008", "1984",                   "George Orwell",  "Fiction",   5);
        Book b9  = new Book("B009", "Freakonomics",           "Levitt & Dubner","Economics", 2);
        Book b10 = new Book("B010", "Educated",               "Tara Westover",  "Biography", 3);
        Book b11 = new Book("B011", "The Selfish Gene",       "Richard Dawkins","Science",   2);
        Book b12 = new Book("B012", "Pride and Prejudice",    "Jane Austen",    "Fiction",   4);

        // Add all books to the shelf (ArrayList) AND the catalogue (HashMap)
        System.out.println("  Stocking the library...");
        for (Book b : new Book[]{b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12}) {
            addBook(b);          // add to ArrayList (shelf)
            catalogueBook(b);    // add to HashMap (catalogue card box)
        }

        System.out.println();
        System.out.println("  All books are now on the shelf:");
        showAllBooks();

        pause();

        // ════════════════════════════════════════════════════════════════
        //  PART 2: FINDING A BOOK — Linear Search vs Binary Search
        // ════════════════════════════════════════════════════════════════
        banner("PART 2 — Finding Books  (Algorithms: Linear Search → Binary Search)", '─');
        System.out.println();
        System.out.println("  PROBLEM: A student asks: \"Do you have 'Cosmos'?\"");
        System.out.println("  The librarian must SEARCH for it.");
        System.out.println();

        System.out.println("  ── METHOD 1: Linear Search (no sorting needed) ─────────────────");
        System.out.println("  Check each book one by one until found.");
        System.out.println("  Worst case: check ALL books. Cost: O(n).");
        System.out.println();
        Book found = linearSearch("Cosmos");
        if (found != null) System.out.println("  Result: " + found);

        System.out.println();
        System.out.println("  ── METHOD 2: Binary Search (needs sorted shelf first) ───────────");
        System.out.println("  Sort the shelf once. Then search by halving each time.");
        System.out.println("  Cost: O(log n) — MUCH faster for large collections.");
        System.out.println();

        ArrayList<Book> sortedByTitle = getSortedByTitle(); // sort first!
        System.out.println("  Shelf sorted alphabetically. Now searching:");
        binarySearch(sortedByTitle, "Cosmos");
        System.out.println();
        binarySearch(sortedByTitle, "Pride and Prejudice");
        System.out.println();
        System.out.println("  Searching for a book we do NOT have:");
        binarySearch(sortedByTitle, "Harry Potter");

        pause();

        // ════════════════════════════════════════════════════════════════
        //  PART 3: INSTANT LOOKUP — HashMap (Catalogue Card Box)
        // ════════════════════════════════════════════════════════════════
        banner("PART 3 — Instant Lookup by ID  (Data Structure: HashMap)", '─');
        System.out.println();
        System.out.println("  PROBLEM: A student shows their library card and says:");
        System.out.println("  \"I want book B008.\" The librarian should find it INSTANTLY.");
        System.out.println();
        System.out.println("  The HashMap (catalogue card box) solves this.");
        System.out.println("  hash(\"B008\") → memory address → Book directly. O(1).");
        System.out.println();

        System.out.println("  Looking up B008...");
        Book lookupResult = findBookById("B008");
        if (lookupResult != null)
            System.out.println("  Found instantly: " + lookupResult);

        System.out.println();
        System.out.println("  Looking up B999 (does not exist)...");
        Book missing = findBookById("B999");
        System.out.println("  Result: " + (missing == null ? "null (not found)" : missing));

        pause();

        // ════════════════════════════════════════════════════════════════
        //  PART 4: STUDENTS ARRIVE — Register them in the HashMap
        // ════════════════════════════════════════════════════════════════
        banner("PART 4 — Registering Students  (Data Structure: HashMap)", '─');
        System.out.println();
        System.out.println("  Students register at the library desk.");
        System.out.println("  Each gets a unique ID. We store them in a HashMap for O(1) lookup.");
        System.out.println();

        Student[] students = {
            new Student("S001", "Aisha Rahman",   "Grade 10"),
            new Student("S002", "Carlos Mendez",  "Grade 11"),
            new Student("S003", "Priya Sharma",   "Grade 10"),
            new Student("S004", "James Osei",     "Grade 12"),
            new Student("S005", "Lin Wei",        "Grade 11"),
            new Student("S006", "Fatima Al-Said", "Grade 9"),
            new Student("T001", "Mr. Krishnan",   "Teacher"),
        };
        for (Student s : students) {
            registerStudent(s);
            System.out.println("  Registered: " + s);
        }

        pause();

        // ════════════════════════════════════════════════════════════════
        //  PART 5: BORROWING DESK QUEUE — Queue (FIFO)
        // ════════════════════════════════════════════════════════════════
        banner("PART 5 — The Borrowing Desk Queue  (Data Structure: Queue)", '─');
        System.out.println();
        System.out.println("  It is break time! Students rush to borrow books.");
        System.out.println("  RULE: First come, first served. This is a QUEUE.");
        System.out.println("  Join at the back. Serve from the front. O(1) for both.");
        System.out.println();

        System.out.println("  Students joining the queue:");
        joinBorrowingQueue("S001"); // Aisha arrives first
        joinBorrowingQueue("S003"); // Priya second
        joinBorrowingQueue("S002"); // Carlos third
        joinBorrowingQueue("S005"); // Lin fourth

        System.out.println();
        showQueue();

        System.out.println();
        System.out.println("  Librarian serves students one by one from the FRONT:");
        System.out.println();
        String served1 = serveNextStudent(); // serves Aisha (first in)
        String served2 = serveNextStudent(); // serves Priya (second in)
        String served3 = serveNextStudent(); // serves Carlos (third in)

        pause();

        // ════════════════════════════════════════════════════════════════
        //  PART 6: BORROW AND RETURN — All Structures Working Together
        // ════════════════════════════════════════════════════════════════
        banner("PART 6 — Borrowing & Returning Books  (All Structures Together)", '─');
        System.out.println();
        System.out.println("  Now students borrow books. This uses:");
        System.out.println("  → HashMap to find the student and book instantly (O(1))");
        System.out.println("  → ArrayList to track which books each student has");
        System.out.println("  → PriorityQueue if a book is unavailable (waiting list)");
        System.out.println();

        System.out.println("  ── Borrowing ───────────────────────────────────────────────────");
        borrowBook("S001", "B008"); // Aisha borrows 1984
        borrowBook("S002", "B001"); // Carlos borrows The Alchemist
        borrowBook("S003", "B005"); // Priya borrows Sapiens
        borrowBook("S004", "B002"); // James borrows A Brief History of Time
        borrowBook("S005", "B008"); // Lin borrows 1984 (another copy)
        borrowBook("S006", "B001"); // Fatima borrows The Alchemist

        System.out.println();
        System.out.println("  ── What happens when a book is fully borrowed? ──────────────────");
        borrowBook("S002", "B002"); // Carlos wants A Brief History — but James has both copies!

        // Teacher wants the same book — will have priority on the waiting list
        System.out.println();
        System.out.println("  ── Teacher requests the same fully-borrowed book ─────────────────");
        addToWaitingList(new WaitingRequest(
            "T001", "Mr. Krishnan", "B002",
            "A Brief History of Time", true // isTeacher = true
        ));

        System.out.println();
        System.out.println("  Current waiting list (teacher gets priority despite arriving later):");
        showWaitingList();

        System.out.println();
        System.out.println("  ── Returning a book triggers the waiting list ───────────────────");
        returnBook("S004", "B002"); // James returns A Brief History

        pause();

        // ════════════════════════════════════════════════════════════════
        //  PART 7: SORTING — Bubble Sort for Popularity
        // ════════════════════════════════════════════════════════════════
        banner("PART 7 — Sorting by Popularity  (Algorithm: Bubble Sort)", '─');
        System.out.println();
        System.out.println("  PROBLEM: Which books are borrowed most?");
        System.out.println("  SOLUTION: Sort by borrow count using Bubble Sort.");
        System.out.println("  Watch each pass bubble the most popular book to the top.");
        System.out.println("  Cost: O(n²) — works well for small lists like ours.");
        System.out.println();

        ArrayList<Book> byPopularity = bubbleSortByPopularity();

        System.out.println("\n  Books sorted by popularity (most borrowed first):");
        System.out.println("  " + "─".repeat(60));
        int rank = 1;
        for (Book b : byPopularity) {
            int count = borrowCount.getOrDefault(b.id, 0);
            if (count > 0) { // only show books that were actually borrowed
                System.out.printf("  #%-2d %-30s (%d borrow%s)%n",
                    rank++, b.title, count, count == 1 ? "" : "s");
            }
        }

        pause();

        // ════════════════════════════════════════════════════════════════
        //  PART 8: MERGE SORT — Sort All Books by Title
        // ════════════════════════════════════════════════════════════════
        banner("PART 8 — Sort All Books by Title  (Algorithm: Merge Sort)", '─');
        System.out.println();
        System.out.println("  PROBLEM: Display all books alphabetically for the annual catalogue.");
        System.out.println("  SOLUTION: Merge Sort — divide into halves, sort each, merge back.");
        System.out.println("  Cost: O(n log n) — much faster than Bubble Sort for large lists.");
        System.out.println();

        ArrayList<Book> forSort = new ArrayList<>(bookShelf);
        System.out.println("  Before sort (first 4 books): " +
            forSort.get(0).title + ", " + forSort.get(1).title +
            ", " + forSort.get(2).title + ", " + forSort.get(3).title);

        mergeSort(forSort, 0, forSort.size() - 1); // sort the full list

        System.out.println("  After sort  (first 4 books): " +
            forSort.get(0).title + ", " + forSort.get(1).title +
            ", " + forSort.get(2).title + ", " + forSort.get(3).title);

        System.out.println("\n  Full catalogue — sorted A to Z:");
        System.out.println("  " + "─".repeat(50));
        for (int i = 0; i < forSort.size(); i++) {
            System.out.printf("  %2d. %s%n", i+1, forSort.get(i).title);
        }

        pause();

        // ════════════════════════════════════════════════════════════════
        //  PART 9: STACK — Undo Feature
        // ════════════════════════════════════════════════════════════════
        banner("PART 9 — Undo Feature  (Data Structure: Stack)", '─');
        System.out.println();
        System.out.println("  CONCEPT: Stack — Last In, First Out (LIFO).");
        System.out.println("  Like a stack of plates. You always take from the TOP.");
        System.out.println("  This is how Ctrl+Z (undo) works in every program.");
        System.out.println();

        System.out.println("  Librarian performs some actions:");
        pushAction("Borrowed: Aisha → '1984'");
        pushAction("Returned: Carlos → 'The Alchemist'");
        pushAction("Added new book: 'Atomic Habits'");
        pushAction("Marked 'Sapiens' as damaged");

        System.out.println();
        System.out.println("  Action history (most recent at top):");
        showActionHistory();

        System.out.println();
        System.out.println("  Oops! Last action was a mistake. Press UNDO:");
        undoLastAction();

        System.out.println();
        System.out.println("  Undo again:");
        undoLastAction();

        System.out.println();
        System.out.println("  Remaining action history:");
        showActionHistory();

        pause();

        // ════════════════════════════════════════════════════════════════
        //  PART 10: REPORTS
        // ════════════════════════════════════════════════════════════════
        banner("PART 10 — Library Reports  (HashMap Grouping)", '─');
        System.out.println();
        System.out.println("  GROUP books by subject — using a HashMap.");
        System.out.println("  One pass through all books. Each book goes into its subject bucket.");
        showBooksBySubject();

        System.out.println();
        System.out.println("  POPULARITY CHART — most borrowed books:");
        System.out.println("  " + "─".repeat(50));
        showPopularityChart();

        // ════════════════════════════════════════════════════════════════
        //  FINAL SUMMARY
        // ════════════════════════════════════════════════════════════════
        pause();
        banner("WHAT WE LEARNED TODAY", '═');
        System.out.println();
        System.out.println("  ┌────────────────────────────┬────────────┬────────────────────────────────────┐");
        System.out.println("  │ Data Structure / Algorithm │ Speed      │ We used it for                     │");
        System.out.println("  ├────────────────────────────┼────────────┼────────────────────────────────────┤");
        summaryRow("ArrayList (shelf)",      "O(1) add",   "Storing all books in order");
        summaryRow("Linear Search",          "O(n)",       "Finding a book without sorting");
        summaryRow("HashMap (catalogue)",    "O(1) lookup","Finding book/student by ID instantly");
        summaryRow("Binary Search",          "O(log n)",   "Finding a book in a sorted shelf");
        summaryRow("Queue (borrow desk)",    "O(1)",       "Fair, first-come-first-served service");
        summaryRow("Priority Queue (waiting)","O(log n)",  "Teachers served before students");
        summaryRow("Bubble Sort",            "O(n²)",      "Ranking books by popularity");
        summaryRow("Merge Sort",             "O(n log n)", "Sorting all books alphabetically");
        summaryRow("Stack (undo)",           "O(1)",       "Undoing the librarian's mistakes");
        summaryRow("HashMap (grouping)",     "O(n)",       "Grouping books by subject");
        System.out.println("  └────────────────────────────┴────────────┴────────────────────────────────────┘");
        System.out.println();
        System.out.println("  KEY INSIGHT:");
        System.out.println("  Every data structure solves a SPECIFIC PROBLEM.");
        System.out.println("  There is no single 'best' structure — the right one depends on");
        System.out.println("  what you need to do with your data most often.");
        System.out.println();
        System.out.println("  A good programmer asks:");
        System.out.println("    'What will I do most?  Find? Add? Remove? Sort?'");
        System.out.println("    Then chooses the structure built for that operation.");
        System.out.println();
        System.out.println("  You have just seen this in action. Well done.");
        System.out.println();
    }

    // ─────────────────────────────────────────────────────────────────────
    //  HELPER METHODS — used by main() for formatting the output
    //  These are not teaching content — just to make the output readable.
    // ─────────────────────────────────────────────────────────────────────

    // Print a decorative section banner
    static void banner(String title, char borderChar) {
        String border = String.valueOf(borderChar).repeat(title.length() + 6);
        System.out.println("\n" + border);
        System.out.println(borderChar + "  " + title + "  " + borderChar);
        System.out.println(border);
    }

    // Print a row in the summary table
    static void summaryRow(String structure, String speed, String usage) {
        System.out.printf("  │ %-28s │ %-10s │ %-34s │%n",
            structure, speed, usage);
    }

    // Print a visible pause marker between sections
    static void pause() {
        System.out.println("\n  " + "· · ·".repeat(14));
    }
}
