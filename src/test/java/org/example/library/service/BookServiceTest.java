package org.example.library.service;

import org.example.library.model.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BookServiceTest {

    private BookService service;

    @BeforeEach
    void setUp() {
        service = new BookService();
    }

    @Test
    void addBook_shouldStoreBook() {
        service.addBook(new Book(1, "Java Basics", "James", "111", "Education"));
        assertEquals(1, service.getAllBooks().size());
    }

    @Test
    void findBookById_shouldReturnBook() {
        service.addBook(new Book(1, "Java Basics", "James", "111", "Education"));
        assertNotNull(service.findBookById(1));
    }

    @Test
    void findBookById_shouldReturnNullWhenMissing() {
        assertNull(service.findBookById(99));
    }

    @Test
    void searchByTitle_shouldIgnoreCase() {
        service.addBook(new Book(1, "Java Basics", "James", "111", "Education"));
        assertEquals(1, service.searchByTitle("JAVA").size());
    }

    @Test
    void searchByAuthor_shouldFindMatch() {
        service.addBook(new Book(1, "Java Basics", "James", "111", "Education"));
        assertEquals(1, service.searchByAuthor("jam").size());
    }

    @Test
    void updateBook_shouldChangeDetails() {
        service.addBook(new Book(1, "Old", "A", "1", "G"));
        assertTrue(service.updateBook(1, "New", "B", "2", "H"));
        assertEquals("New", service.findBookById(1).getTitle());
    }

    @Test
    void deleteBook_shouldRemoveBook() {
        service.addBook(new Book(1, "Java Basics", "James", "111", "Education"));
        assertTrue(service.deleteBook(1));
        assertTrue(service.getAllBooks().isEmpty());
    }

    @Test
    void deleteBook_shouldReturnFalseWhenMissing() {
        assertFalse(service.deleteBook(99));
    }
}