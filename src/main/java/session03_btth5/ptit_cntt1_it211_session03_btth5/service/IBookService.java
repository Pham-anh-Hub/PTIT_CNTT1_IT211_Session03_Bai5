package session03_btth5.ptit_cntt1_it211_session03_btth5.service;

import org.springframework.http.ResponseEntity;
import session03_btth5.ptit_cntt1_it211_session03_btth5.model.entity.Book;

import java.util.List;
import java.util.Optional;

public interface IBookService {
     ResponseEntity<?> getBookById(Long id);
     ResponseEntity<?> getBookWithAuthor(String author);

     Book addBook(Book book);
     ResponseEntity<?> updateBook(Book book, Long id);

     ResponseEntity<?> deleteBook(Long id);

}
