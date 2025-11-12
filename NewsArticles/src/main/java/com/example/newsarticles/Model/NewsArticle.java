package com.example.newsarticles.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class NewsArticle {
    @NotEmpty(message = "ID can not be empty")
    private String ID;

    @NotEmpty(message = "title can not be empty")
    @Size(max = 100, message = "title can not be longer than 100 character")
    private String title;

    @NotEmpty(message = "author can not be Empty")
    @Size(min=5,max = 20,message = "author must be 5-20 character long")
    private String author;

    @NotEmpty(message = "content can not be empty")
    @Size(min = 201, message = "content must be at least 200 characters long")
    private String content;

    @NotEmpty(message = "article must have category")
    @Pattern(regexp = "^(politics|sports|technology)?$", message = "category must be politics, sports, or technology")
    private String category;

    @NotEmpty(message = "must add a URL image")
    private String imageURL;


    private boolean isPublished=false;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime publishDate;
}
