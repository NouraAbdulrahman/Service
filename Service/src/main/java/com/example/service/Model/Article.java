package com.example.service.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.util.Map;

@Data
@AllArgsConstructor
public class Article {

    @NotEmpty(message = "ID should not be empty")
    private String ID;
    @NotEmpty(message = "title should not be empty")
    @Size(max = 100,message = "Maximum length of 100 characters")
    private String title;
    @NotEmpty(message = "author should not be empty")
    @Size(min = 5,message = "should be size more then 4")
    @Size(max = 20,message = "should be Maximum length of 200 characters")
    private String author;
    @NotEmpty(message = "content should not be empty")
    @Size(min = 200,message = "must be more then 200 characters")
    private String content;
    @NotEmpty(message = "category should not be empty")
    @Pattern(regexp = "Politics|sports|technology",message = "should be Politics or sports or technology")
    private String category;
     @NotEmpty(message = "imageUrl should not be empty")
    private String imageUrl;
    private boolean isPublished=false;
    private LocalDate publishDate;

}
