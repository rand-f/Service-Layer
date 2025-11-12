package com.example.newsarticles.Controller;

import com.example.newsarticles.ApiResponse.ApiResponse;
import com.example.newsarticles.Model.NewsArticle;
import com.example.newsarticles.Service.NewsArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/news-articles")
@RequiredArgsConstructor
public class NewsArticlesController {

    private final NewsArticleService newsArticleService;

    @GetMapping("/get")
    public ResponseEntity<?> getArticles(){
        return ResponseEntity.status(200).body(newsArticleService.getNewsArticles());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addArticle(@RequestBody @Valid NewsArticle newsArticle, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        newsArticleService.addArticle(newsArticle);
        return ResponseEntity.status(200).body(new ApiResponse("article added successfully"));
    }

    @PutMapping("/update/{ID}")
    public ResponseEntity<?> updateArticle(@PathVariable String ID, @RequestBody @Valid NewsArticle newsArticle, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean found = newsArticleService.updateArticle(ID,newsArticle);
        if(!found){
            return ResponseEntity.status(400).body(new ApiResponse("article not found"));
        }
        return ResponseEntity.status(200).body("article has been updated");
    }

    @DeleteMapping("/delete/{ID}")
    public ResponseEntity<?> deleteArticle(@PathVariable String ID){
        boolean found = newsArticleService.deleteArticle(ID);
        if(!found){
            return ResponseEntity.status(400).body(new ApiResponse("article not found"));
        }
        return ResponseEntity.status(200).body("article has been deleted");
    }

    @PutMapping("/publish/{ID}")
    public ResponseEntity<?> publishArticle(@PathVariable String ID){
        int found = newsArticleService.publishArticle(ID);
        if(found==1){
            return ResponseEntity.status(400).body(new ApiResponse("article already published"));
        }
        if (found==3){
            return ResponseEntity.status(400).body(new ApiResponse("article not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("article has been published"));
    }

    @GetMapping("/get-published")
    public ResponseEntity<?> getPublishedArticles(){
        ArrayList<NewsArticle> published = newsArticleService.getPublishedArticles();
        if(published.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("no published article not found"));
        }
        return ResponseEntity.status(200).body(published);
    }

    @GetMapping("/get-by-category/{category}")
    public ResponseEntity<?> getArticlesByCategory(@PathVariable String category){
        ArrayList<NewsArticle> sameCategory=newsArticleService.getByCategory(category);
        if(sameCategory.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("no article with this category not found"));
        }
        return ResponseEntity.status(200).body(sameCategory);
    }

}
