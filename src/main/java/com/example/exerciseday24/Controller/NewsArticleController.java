package com.example.exerciseday24.Controller;

import com.example.exerciseday24.Api.ApiResponse;
import com.example.exerciseday24.Model.NewsArticle;
import com.example.exerciseday24.Service.NewsArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.View;

@RestController
@RequestMapping("/api/v1/news")
@RequiredArgsConstructor
public class NewsArticleController {

    //Endpoints:
    //1. Get all NewsArticles.
    //2. Add a NewsArticle.
    //3. Update a NewsArticle.
    //4. Delete a NewsArticle.
    //5. Publish NewsArticles.
    //6. Get all Published NewsArticles. 7. Get NewsArticles by Category.



    private final NewsArticleService newsArticleService;


    @GetMapping("/get")
    public ResponseEntity<?> getAll(){

        return ResponseEntity.status(200).body(newsArticleService.getAll());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addArticle(@Valid @RequestBody NewsArticle article, Errors errors){

        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        newsArticleService.addArticle(article);
        return ResponseEntity.status(200).body("Article has been added successfully !");
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateArticle(@Valid @RequestBody NewsArticle article, Errors errors, @PathVariable String id){

        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        boolean isUpdated = newsArticleService.updateArticle(id,article);

        if (isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("Article has been updated successfully !"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Article has been updated successfully !"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteArticle(@PathVariable String id, Errors errors){

        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        boolean isDeleted = newsArticleService.deleteArticle(id);

        if (isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Article has been deleted successfully !"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Article has not been found !"));
    }

    @GetMapping("/get/{category}")
    public ResponseEntity<?> searchArticle(@PathVariable String category){
        return ResponseEntity.status(200).body(newsArticleService.getCategories(category));
    }

    @PostMapping("/publish/{id}")
    public ResponseEntity<?> publishing(@PathVariable String id){
        boolean isPublished = newsArticleService.publishArticle(id);

        if(isPublished){
            return ResponseEntity.status(200).body(new ApiResponse("Article published successfully !"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Article published successfully !"));
    }

    @GetMapping("/get/out")
    public ResponseEntity<?> getPublished(){
        return ResponseEntity.status(200).body(newsArticleService.getPublishedArticles());
    }
















}
