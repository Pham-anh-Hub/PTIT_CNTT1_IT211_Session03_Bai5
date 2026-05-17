package session03_btth5.ptit_cntt1_it211_session03_btth5.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import session03_btth5.ptit_cntt1_it211_session03_btth5.model.entity.Book;
import session03_btth5.ptit_cntt1_it211_session03_btth5.service.IBookService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/books")
@RequiredArgsConstructor
public class BookController {

    private final IBookService bookService;

//    	Lấy danh sách tất cả sách (mỗi sách gồm: id, title, author, year, available).
    @GetMapping
    public ResponseEntity<?> getAllBooks(
            @RequestParam(name = "author", defaultValue = "") String author
    ){
        return bookService.getBookWithAuthor(author);

    }

//    	Lấy chi tiết một sách theo id.
    @GetMapping("{id}")
    public ResponseEntity<?> getBookById(@PathVariable("id") Long id){
        return bookService.getBookById(id);
    }

//    o	Thêm một sách mới.
    @PostMapping("/add")
    public ResponseEntity<Book> insertNewBook(@RequestBody Book book){
        return ResponseEntity.status(HttpStatus.CREATED).body(bookService.addBook(book));
    }
//
//  Cập nhật toàn bộ thông tin sách theo id.
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateExistBook(@RequestBody Book book, @PathVariable("id")Long id){
        return bookService.updateBook(book, id);
    }
//
//    o	Xóa một sách theo id.
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteBookById(@PathVariable("id") Long id){
        return bookService.deleteBook(id);
    }
//
}
