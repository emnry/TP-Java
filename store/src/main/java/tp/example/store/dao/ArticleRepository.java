package tp.example.store.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import tp.example.store.bo.Article;

public interface ArticleRepository extends JpaRepository<Article, Long> {
}