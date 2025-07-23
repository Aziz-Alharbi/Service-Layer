package com.example.exerciseday24.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.cglib.core.Local;


import java.time.LocalDate;


@Data
@AllArgsConstructor
public class NewsArticle {

    @NotNull
    private String id;
    //- Cannot be null.


    @NotNull
    @Size(max = 100)
    private String title;
    //- Cannot be null.
    //- Maximum length of 100 characters.


    @NotNull
//    @Min(4)
//    @Max(20)
    @Size(min = 5, max = 20)
    private String author;
    //- Cannot be null.
    //- Must be more than 4 characters.
    //- Maximum length of 20 characters.


    @NotNull
//    @Min(200)
    @Size(min = 201)
    private String content;
    //- Cannot be null.
    //- Must be more than 200 characters.


    @NotNull
    @Pattern(regexp = "^(politics|sports|technology)$", message = "Must be 'politics' or 'sports' or 'technology'")
    private String category;
    //- Cannot be null.
    //- Must be either "politics", " sports" or " technology" only.


    @NotNull
    private String imageUrl;
    //- Cannot be null.


    private boolean isPublished = false;

    private LocalDate publishDate;

}
