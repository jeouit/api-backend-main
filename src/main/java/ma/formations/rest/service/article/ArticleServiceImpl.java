package ma.formations.rest.service.article;

import lombok.AllArgsConstructor;
import ma.formations.rest.dtos.article.*;
import ma.formations.rest.entites.Article;
import ma.formations.rest.repositories.ArticleRepository;
import ma.formations.rest.service.exception.BusinessException;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@AllArgsConstructor
public class ArticleServiceImpl implements IArticleService {

    private final ArticleRepository articleRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<ArticleDto> getAllArticles() {
        return articleRepository.findAll().stream().
                map(bo -> modelMapper.map(bo, ArticleDto.class)).
                collect(Collectors.toList());
    }

    @Override
    public AddArticleResponse createArticle(AddArticleRequest addArticleRequest) {
        Article bo = modelMapper.map(addArticleRequest, Article.class);
        String description = bo.getDescription();


        articleRepository.findByDescription(description).ifPresent(a ->
                {
                    throw new BusinessException(String.format("Article with the same description [%s] exist", description));
                }
        );

        AddArticleResponse response = modelMapper.map(articleRepository.save(bo), AddArticleResponse.class);
        response.setMessage(String.format("Article : [Description= %s,Price= %s, Quantity= %s] was created with success",
                response.getDescription(), response.getPrice(), response.getQuantity()));
        return response;
    }


    @Override
    public UpdateArticleResponse updateArticle(Long id, UpdateArticleRequest updateArticleRequest) {
        Article articleToPersist = modelMapper.map(updateArticleRequest, Article.class);
        Article articleFound = articleRepository.findById(id).orElseThrow(
                () -> new BusinessException(String.format("No Article with id [%s] exist !", id))
        );
        articleFound.setId(articleFound.getId());
        UpdateArticleResponse updateArticleResponse = modelMapper.map(articleRepository.save(articleToPersist), UpdateArticleResponse.class);
        updateArticleResponse.setMessage(String.format("Article id=%s is updated with success", id));
        return updateArticleResponse;
    }

    @Override
    public ArticleDto getArticleByDescription(String description) {
        return modelMapper.map(articleRepository.findByDescription(description).orElseThrow(
                        () -> new BusinessException(String.format("No Article with description [%s] exist !", description))),
                ArticleDto.class);
    }

    @Override
    public String deleteArticleByDescription(String description) {
        if (description == null || description.isEmpty())
            throw new BusinessException("Enter a correct description");
        Article articleFound = articleRepository.findAll().stream().filter(bo -> bo.getDescription().equals(description)).findFirst().orElseThrow(
                () -> new BusinessException(String.format("No Article with identity %s exist in database", description))
        );
        articleRepository.delete(articleFound);
        return String.format("Article with description %s is deleted with success", description);

    }

    @Override
    public ArticleDto getArticleById(Long id) {
        return modelMapper.map(articleRepository.findById(id).
                        orElseThrow(() -> new BusinessException(String.format("No Article with id=%s exist", id))),
                ArticleDto.class);
    }

    @Override
    public String deleteArticleById(Long id) {
        Article article = articleRepository.findById(id).
                orElseThrow(() -> new BusinessException(String.format("No article with id=%s exist", id)));

        articleRepository.delete(article);
        return String.format("Article with id=%s was removed with success", id);
    }

    @Override
    public List<ArticleDto> findAll(String description, Integer page, Integer size) {

        if (page == null || page < 0) {
            new BusinessException("page value invalid !!");
        }

        if (size == null || size <= 0) {
            new BusinessException("size value invalid !!");
        }

        if (description == null || description.isEmpty()) {
            return articleRepository.findAll(PageRequest.of(page, size, Sort.by("description"))).
                    getContent().
                    stream().
                    map(bo -> modelMapper.map(bo, ArticleDto.class)).
                    toList();
        }
        return articleRepository.findByDescriptionContainingIgnoreCase(description, PageRequest.of(page, size, Sort.by("description"))).
                getContent().
                stream().
                map(bo -> modelMapper.map(bo, ArticleDto.class)).
                toList();
    }
}
