package tp.example.store.rest;

import tp.example.store.bo.Article;
import tp.example.store.dao.ArticleRepository;
import tp.example.store.service.ArticleService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import tp.example.store.service.Response;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/articles")
public class ArticleRestController {

    private final ArticleService articleService;

    public ArticleRestController(ArticleService articleService) {
        this.articleService = articleService;
    }

    // getall /articles
    @GetMapping(produces = "application/json")
    public Response<List<Article>> getAll() {
        return articleService.getAll();
    }

    // id /articles/{id}
    @GetMapping(path = "/{id}", produces = "application/json")
    public Response<Article> getById(@PathVariable Long id) {
        return articleService.getById(id);
    }

    // save /articles
    @PostMapping(produces = "application/json")
    public Response<Article> save(@RequestBody Article article) {
        return articleService.save(article);
    }

    // delete /articles/{id}
    @DeleteMapping(path = "/{id}", produces = "application/json")
    public Response<String> delete(@PathVariable Long id) {
        return articleService.delete(id);
    }

}