package tp.example.store.service;

import tp.example.store.service.Response;
import tp.example.store.bo.Article;
import tp.example.store.dao.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tp.example.store.LocaleHelper;

import java.util.List;
import java.util.Optional;


@Service
public class ArticleService {

    @Autowired
    private ArticleRepository articleRepository;

    @Autowired
    LocaleHelper localeHelper;

    public Response<List<Article>> getAll() {

        List<Article> articles = articleRepository.findAll();

        return new Response<>(
                "202",
                localeHelper.i18n("articles.getAll.success"),
                articles
        );
    }

    public Response<Article> getById(Long id) {

        Article article = articleRepository.findById(id).orElse(null);

        if(article != null) {
            return new Response<>(
                    "202",
                    localeHelper.i18n("articles.getById.found"),
                    article
            );
        }

        return new Response<>(
                "703",
                localeHelper.i18n("articles.getById.notFound"),
                null
        );
    }

    public Response<Article> save(Article article) {

        Article saved = articleRepository.save(article);

        if (article.getId() != null && articleRepository.existsById(article.getId())) {

        return new Response<>(
                    "203",
                    localeHelper.i18n("articles.save.updated"),
                saved
            );
        }

        return new Response<>(
                "202",
                localeHelper.i18n("articles.save.created"),
                saved
        );
    }

    public Response<String> delete(Long id) {

        if(articleRepository.existsById(id)) {

            articleRepository.deleteById(id);

            return new Response<>(
                    "202",
                    localeHelper.i18n("articles.delete.success"),
                    "Deleted"
            );
        }

        return new Response<>(
                "703",
                localeHelper.i18n("articles.delete.notFound"),
                "No data"
        );
    }
}
