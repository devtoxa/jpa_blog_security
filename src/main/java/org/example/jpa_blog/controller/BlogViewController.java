package org.example.jpa_blog.controller;

import lombok.RequiredArgsConstructor;
import org.example.jpa_blog.domain.Article;
import org.example.jpa_blog.dto.ArticleListViewResponse;
import org.example.jpa_blog.dto.ArticleViewResponse;
import org.example.jpa_blog.service.BlogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class BlogViewController {
    private  final BlogService blogService;
    @GetMapping("/")
    public  String home(){
        return "redirect:/articles";
    }
    //추가 및 수정화면
    @GetMapping("/new-article")
    public  String newArticle(@RequestParam(required = false) Long id, Model model){
        //id가 없으면 추가
        if(id == null){
            model.addAttribute("article", new ArticleViewResponse());
        }else{  //id 있으면 수정화면
          Article article =  blogService.findById(id);
          model.addAttribute("article", new ArticleViewResponse(article));
        }
        return  "newArticle";
    }
    //전체보기
    @GetMapping("/articles")
    public  String getArticles(Model model){
         List<ArticleListViewResponse> articles
                 = blogService.findAll().stream()
                               .map(ArticleListViewResponse :: new)
                               .toList();
         model.addAttribute("articles", articles);
         return "articleList";
    }
    //상세보기
    @GetMapping("/articles/{id}")
    public String getArticle(@PathVariable Long id, Model model){
      Article article = blogService.findById(id);
      model.addAttribute("article",new ArticleViewResponse(article));
      return "article";
    }
}
