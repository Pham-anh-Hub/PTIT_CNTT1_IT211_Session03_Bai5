package session03_btth5.ptit_cntt1_it211_session03_btth5.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import session03_btth5.ptit_cntt1_it211_session03_btth5.model.entity.Book;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    @Query("""
            select b from Book b where b.author like concat('%', :author, '%')
            """)
    List<Book> getAllBookWithAuthor(@Param("author") String author);
}
