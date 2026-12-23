package com.example.service.Controller;


import com.example.service.Api.ApiResponse;
import com.example.service.Model.Article;
import com.example.service.Service.ArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.tokens.Token;

import java.util.ArrayList;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/article")
public class ArticleController {
    private final ArticleService service;

    //--------------------------------------------------------
    @GetMapping("/get")
    public ResponseEntity<?> get() {
        ArrayList<Article> articles = service.getArticles();
        return ResponseEntity.status(200).body(articles);
    }

    //--------------------------------------------------
    @PostMapping("/add")
    public ResponseEntity<?> addArticle(@RequestBody @Valid Article article, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        service.addArticle(article);
        return ResponseEntity.status(200).body(new ApiResponse("Article add successfully"));

    }

    //-----------------------------------------------------------------
    @PutMapping("/update/{ID}")
    public ResponseEntity<?> updateArticle(@PathVariable("ID") String ID, @RequestBody @Valid Article article, Errors errors) {

        if (errors.hasErrors()) {

            String message = errors.getFieldError().getDefaultMessage();

            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdate = service.updateArticle(ID, article);

        if (isUpdate) {

            return ResponseEntity.status(200).body(new ApiResponse("Article updated successfully"));
        }

        return ResponseEntity.status(404)
                .body(new ApiResponse("Article not found"));
    }

    //------------------DELETE-----------------------------------------------
    @DeleteMapping("/delete/{ID}")
    public ResponseEntity<?> deleteArticle(@PathVariable("ID") String ID) {

        boolean isDeleted = service.deleteArticle(ID);

        if (isDeleted) {

            return ResponseEntity.status(200).body(new ApiResponse("Article deleted successfully"));
        }

        return ResponseEntity.status(404).body(new ApiResponse("Article not found"));
    }
    //-----------------------------------------------------------------

    @PutMapping("/publish/{ID}")
    public ResponseEntity<?> publishArticle(@PathVariable("ID") String ID) {

        boolean isPublished = service.publishArticle(ID);

        if (isPublished) {

            return ResponseEntity.status(200).body(new ApiResponse("Article published successfully"));
        }

        return ResponseEntity.status(404).body(new ApiResponse("Article not found"));
    }
    //-----------------------------------------------------------------
    @GetMapping("/published")
    public ResponseEntity<?> getPublishedArticles() {

        return ResponseEntity.status(200).body(service.getPublishedArticles());
    }
    //-----------------------------------------------------------------

    @GetMapping("/category/{category}")
    public ResponseEntity<?> getArticlesByCategory(@PathVariable("category") String category) {

        if (!category.equals("politics") && !category.equals("sports") && !category.equals("technology")) {

            return ResponseEntity.status(400).body(new ApiResponse("Invalid category"));
        }

        return ResponseEntity.status(200).body(service.getArticlesByCategory(category));
    }
}
