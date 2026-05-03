package ma.formations.rest.repositories;

import ma.formations.rest.entites.Article;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    Optional<Article> findByDescription(String description);

    Page<Article> findByDescriptionContainingIgnoreCase(String description, Pageable pageable);

}
