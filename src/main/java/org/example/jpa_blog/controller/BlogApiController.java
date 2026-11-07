package org.example.jpa_blog.controller;

import lombok.RequiredArgsConstructor;
import org.example.jpa_blog.domain.Article;
import org.example.jpa_blog.dto.AddArticleRequest;
import org.example.jpa_blog.dto.UpdateArticleRequest;
import org.example.jpa_blog.service.BlogService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController  // @Controller + @ResponseBody
@RequiredArgsConstructor
@RequestMapping("/api")
public class BlogApiController {
    private  final BlogService blogService;
    //수정
    @PutMapping("articles/{id}")
    public ResponseEntity<Article> updateArticle(@PathVariable long id,
            @RequestBody UpdateArticleRequest request){
      Article updatedArticle =  blogService.update(id,request);

      return ResponseEntity.ok().body(updatedArticle);
    }
    //삭제
    @DeleteMapping("articles/{id}")
    public ResponseEntity<Void>  deleteArticle(@PathVariable long id){
        blogService.delete(id);
        return ResponseEntity.ok().build();
    }

    //추가
    @PostMapping("articles")
    public  ResponseEntity<Article> addArticle(@RequestBody AddArticleRequest request){
       Article savedArticle =   blogService.save(request);
       return ResponseEntity.status(HttpStatus.CREATED)
               .body(savedArticle);
    }
}
