package com.example.exerciseservice.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.AssertFalse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;

@Data
@AllArgsConstructor
public class NewsArticle {
    @NotEmpty(message = "Id can not be empty ")
    private String ID;
    @NotEmpty(message = "title can not be empty ")
    @Size(max=100)
    private String title ;
    @NotEmpty(message = "author can not be empty ")
    @Size(min=4,max=20)
    private String author;
    @NotEmpty(message = "content can not be empty ")
    @Size(min=200)
    private  String content;
    @NotEmpty(message = "category can not be empty")
    @Pattern(regexp = "^(politics|sport|technology)$+",message = "category MUST be politics, sport or technology ")
    private  String category;
    @NotEmpty(message = " img Url can not be empty")
    private  String imgUrl;
    @AssertFalse
    private  boolean isPublished;
    @JsonFormat( pattern = "yyyy-MM-dd")
    private Date publishDate ;



}