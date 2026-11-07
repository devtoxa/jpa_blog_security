package org.example.jpa_blog.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.jpa_blog.domain.Article;
import org.example.jpa_blog.dto.AddArticleRequest;
import org.example.jpa_blog.dto.UpdateArticleRequest;
import org.example.jpa_blog.repository.BlogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BlogService {
    private final BlogRepository blogRepository;
    //수정
    @Transactional
    public Article update(long id, UpdateArticleRequest request){
     Article article = blogRepository.findById(id)
             .orElseThrow(()->new IllegalArgumentException("not found :" +id));
     // article->수정 전 객체
     // request -> 수정할 내용을 가진 객체
     article.update(request.getTitle(), request.getContent());
     return  article;
    }
    //전체보기
    public List<Article> findAll(){
        return  blogRepository.findAll();
    }

    //상세보기
    public Article findById(Long id) {
        return  blogRepository.findById(id)
                .orElseThrow(()->new IllegalArgumentException("not found: "+ id));
    }
    //추가
    public Article save(AddArticleRequest request) {
        return  blogRepository.save(request.toEntity());
    }

    public void delete(long id) {
        blogRepository.deleteById(id);
    }

}
