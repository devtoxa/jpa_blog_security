package org.example.jpa_blog.dto;

import lombok.Getter;
import org.example.jpa_blog.domain.Article;

import java.time.LocalDateTime;

@Getter
public class ArticleListViewResponse {
    private final Long id;
    private final String title;
    private final String content;
    //Article -- > ArticleListViewResponse
    public ArticleListViewResponse(Article article){
       this.id = article.getId();
       this.title = article.getTitle();
       this.content = article.getContent();
    }
}
