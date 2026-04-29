package com.example.exerciseservice.Controller;

import com.example.exerciseservice.API.ApiResponse;
import com.example.exerciseservice.Model.NewsArticle;
import com.example.exerciseservice.servieses.NewsArticleServices;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/news-article")
@RequiredArgsConstructor
public class NewsArticleController {
    private final NewsArticleServices newsArticleServices ;
    @GetMapping("/get")
    public ResponseEntity<?> getNewsArticles(){
        return ResponseEntity.status(200).body(newsArticleServices.getNewsArticles());
    }
    @PostMapping("/add")
    public ResponseEntity<?> addNewsArticle(@RequestBody @Valid NewsArticle newsArticle , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isAdded = newsArticleServices.addNewsArticles(newsArticle);
            if (isAdded){
                return ResponseEntity.status(200).body(new ApiResponse("News Article  added successfully"));
            }else return ResponseEntity.status(400).body(new ApiResponse(" ID does exist ! "));
        }
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateNewsArticle(@PathVariable String id , @RequestBody @Valid NewsArticle newsArticle,Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isUpdated = newsArticleServices.updateNewsArticles(id, newsArticle);
        if (isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse ("News Article updated successfully "));

        }else return ResponseEntity.status(400).body(new ApiResponse("News Article  is not found "));

    }
    @DeleteMapping("delete/{id}")
    public ResponseEntity<?> deleteNewsArticle(@PathVariable String id ){
        boolean isDeleted= newsArticleServices.deleteNewsArticles(id);
        if (isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse ("News Article deleted successfully "));

        }else return ResponseEntity.status(400).body(new ApiResponse("News Article  is not found "));
    }
    @PutMapping("/publish-news-article/{id}")
    public ResponseEntity<?> PublishNewsArticle(@PathVariable String id ){
        boolean isPublish= newsArticleServices.PublishNewsArticles(id);
        if (isPublish){
            return ResponseEntity.status(200).body(new ApiResponse (" Article  Published successfully "));

        }else return ResponseEntity.status(400).body(new ApiResponse("News Article  is not found "));

    }
    @GetMapping("/published-news-article")
    public  ResponseEntity<?> PublishedNewsArticles(){
        if (newsArticleServices.PublishedNewsArticles().isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse(" NO Published News Article  is  found "));
        }
         return ResponseEntity.status(200).body(newsArticleServices.PublishedNewsArticles());

    }
    @GetMapping("/news-article-category/{category}")
    public ResponseEntity<?> NewsArticlesCategory(@PathVariable String category){
        if (category.equals("politics")||category.equals("sport")||category.equals("technology")) {
            if (newsArticleServices.NewsArticlesCategory(category).isEmpty()) {
                return ResponseEntity.status(400).body(new ApiResponse(" NO News Article in the category is found "));
            }
            return ResponseEntity.status(200).body(newsArticleServices.NewsArticlesCategory(category));
        } else return ResponseEntity.status(400).body(new ApiResponse("invalid category input "));

    }


    }


