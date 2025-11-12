package inspringboot.newsarticle.Controller;

import inspringboot.newsarticle.ApiResponse.ApiResponse;
import inspringboot.newsarticle.Model.NewsArticle;
import inspringboot.newsarticle.Service.NewsArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/NewsArticle")
@RequiredArgsConstructor
public class NewsArticleController {

    private final NewsArticleService  newsArticleService ;

    @GetMapping("/get-news")
    public ResponseEntity<?> getNews(){
        return ResponseEntity.status(200).body(newsArticleService.getNews());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addNews(@RequestBody @Valid NewsArticle newsArticle, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(200).body(message);
        }
        newsArticleService.addNews(newsArticle);
        return ResponseEntity.status(200).body(new ApiResponse("added successfully"));
    }


    @PutMapping("/update-news/{id}")
    public ResponseEntity<?> updateNews(@PathVariable String id,@RequestBody @Valid NewsArticle newsArticle,Errors errors){
        if(errors.hasErrors()){
             String message = errors.getFieldError().getDefaultMessage();
             return ResponseEntity.status(400).body(message);
        }
        newsArticleService.updateNews(id,newsArticle);
        return ResponseEntity.status(200).body(new ApiResponse("update successfully"));

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteNews(@PathVariable String id){
        if(newsArticleService.deleteNews(id))
            return ResponseEntity.status(200).body(new ApiResponse("delete successfully"));
        else
            return ResponseEntity.status(400).body(new ApiResponse("not found"));
    }

    @GetMapping("/published")
    public ResponseEntity<?> getPublished() {
        return ResponseEntity.ok(newsArticleService.getPublished());
    }


    @GetMapping("/category/{category}")
    public ResponseEntity<?> getByCategory(@PathVariable String category) {
        return ResponseEntity.ok(newsArticleService.getByCategory(category));
    }



}
