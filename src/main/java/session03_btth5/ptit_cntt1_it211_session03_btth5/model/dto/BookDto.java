package session03_btth5.ptit_cntt1_it211_session03_btth5.model.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class BookDto {
    private Long id;
    private String title;
    private String author;
    private int year;
    private boolean available;
}
