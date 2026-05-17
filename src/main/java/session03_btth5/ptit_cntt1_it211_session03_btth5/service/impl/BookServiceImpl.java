package session03_btth5.ptit_cntt1_it211_session03_btth5.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import session03_btth5.ptit_cntt1_it211_session03_btth5.model.entity.Book;
import session03_btth5.ptit_cntt1_it211_session03_btth5.repository.BookRepository;
import session03_btth5.ptit_cntt1_it211_session03_btth5.service.IBookService;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements IBookService {
    private final BookRepository bookRepository;

    @Override
    public ResponseEntity<?> getBookById(Long id) {
        Book result = bookRepository.findById(id).orElse(null);
        if (result == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Không có sách cần tìm");
        }
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @Override
    public ResponseEntity<?> getBookWithAuthor(String author) {

        List<Book> bookResults = bookRepository.getAllBookWithAuthor(author);
        if(bookResults.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Không có sách cần tìm");
        }
        return ResponseEntity.status(HttpStatus.OK).body(bookResults);
    }

    @Override
    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public ResponseEntity<?> updateBook(Book book, Long id) {
        Optional<Book> bookExist = bookRepository.findById(id);

        if(bookExist.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Sách cần cập nhật không tồn tại");
        }
        Book existingBook = bookExist.get();

        existingBook.setTitle(book.getTitle());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setYear(book.getYear());
        existingBook.setAvailable(book.isAvailable());

        Book bookUpdated = bookRepository.save(existingBook);
        return ResponseEntity.status(HttpStatus.OK).body(bookUpdated);
    }

    @Override
    public ResponseEntity<?> deleteBook(Long id) {
        Optional<Book> bookExist = bookRepository.findById(id);
        if(bookExist.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Sách cần xóa không tồn tại");
        }

        bookRepository.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Xóa sách với id " + id + " thành công");
    }
}
