package ttv.poltoraha.pivka.app.serviceImpl;

import lombok.val;
import org.aspectj.lang.annotation.Before;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import ttv.poltoraha.pivka.entity.Author;
import ttv.poltoraha.pivka.entity.Book;
import ttv.poltoraha.pivka.repository.AuthorRepository;
import ttv.poltoraha.pivka.repository.BookRepository;
import ttv.poltoraha.pivka.serviceImpl.AuthorServiceImpl;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.util.AssertionErrors.assertTrue;


@SpringBootTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
@Transactional
public class AuthorServiceImplTest {

    @Autowired
    AuthorServiceImpl authorService;

    @Autowired
    AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    private Author author;
    private Book book;

    @BeforeEach
    void setUp() {
        author = authorRepository.findById(1).get();
        book = bookRepository.findById(2).get();
    }

//    @Test
//    void testCreateAuthor() {
//        System.out.println("Authors before: " + authorRepository.findAll());
//        Author newTestAuthor = new Author();
//        newTestAuthor.setFullName("Test");
//        newTestAuthor.setAvgRating(3.2);
//
//        Book newBook = bookRepository.findById(1).get();
//        List<Book> books = new ArrayList<>();
//        books.add(newBook);
//
//        newTestAuthor.setBooks(books);
//
//
//        authorService.create(newTestAuthor);
//
//        System.out.println("Authors after: " + authorRepository.findAll());
//        assertTrue(
//                "Author not created",
//                authorRepository.findAll()
//                                .stream()
//                                .anyMatch(a -> a.getFullName().equals("Test"))
//                );
//    } Я ХУЙ ПОЙМИ КАК СДЕЛАТЬ ЭТОТ ТЕСТ

    @Test
    void testDeleteAuthor_Success() {
        val id = author.getId();

        authorService.delete(id);

        assertFalse(authorRepository.findById(id).isPresent());
    }

    @Test
    void testDeleteAuthor_NotFound() {
        assertDoesNotThrow(() -> authorService.delete(999));
    }

    @Test
    void testAddBook_Success() {
        val id = author.getId();

        authorService.addBook(id, book);

        val updatedAuthor = authorRepository.findById(id).orElseThrow();
        assertTrue("Book should be added to author",updatedAuthor.getBooks().contains(book));
    }

    @Test
    void testAddBook_AuthorNotFound() {
        assertThrows(RuntimeException.class,
                () -> authorService.addBook(999, book));
    }

    @Test
    void testGetTopAuthorsByTag_Empty() {
        val result = authorService.getTopAuthorsByTag("nonexistent_tag", 5);
        assertTrue("Not found",result.isEmpty());
    }
}
