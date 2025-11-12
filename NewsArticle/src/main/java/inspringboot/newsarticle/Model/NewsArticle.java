package inspringboot.newsarticle.Model;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class NewsArticle {

    @NotEmpty
    private String id ;

    @NotEmpty
    @Size(max =100 ,message = "maximum length 100")
    private String title;

    @NotEmpty
    @Size(min = 4,max=20 ,message = "the length most be between 4 - 20")
    private String author ;

    @NotEmpty
    @Size(min = 200 ,message = "Most be more than 200")
    private String content ;

    @NotEmpty
    @Pattern(regexp = "^(politics|sport|technology)$",message =  "category must be either 'politics', 'sports', or 'technology'")
    private String category ;

    @NotEmpty
    private String imageUrl;

    private boolean isPublished = false ;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime publishDate;

}
