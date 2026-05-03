package ma.formations.rest.service.article;

import ma.formations.rest.dtos.article.*;

import java.util.List;

public interface IArticleService {
    List<ArticleDto> getAllArticles();

    AddArticleResponse createArticle(AddArticleRequest addArticleRequest);

    UpdateArticleResponse updateArticle(Long id, UpdateArticleRequest updateArticleRequest);

    ArticleDto getArticleByDescription(String description);

    String deleteArticleByDescription(String description);

    ArticleDto getArticleById(Long id);

    String deleteArticleById(Long id);

    List<ArticleDto> findAll(String description, Integer page, Integer size);
}
