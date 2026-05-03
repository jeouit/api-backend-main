package ma.formations.rest.presentation;

import jakarta.validation.Valid;
import ma.formations.rest.dtos.article.*;
import ma.formations.rest.service.article.IArticleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/articles")
@CrossOrigin("http://localhost:3000/")
@PreAuthorize("hasAnyRole('ADMIN','CLIENT')")
public class ArticleRestController {

    private final IArticleService articleService;

    public ArticleRestController(IArticleService articleService) {
        this.articleService = articleService;
    }

    @GetMapping("")
    @PreAuthorize("hasAuthority('GET_ALL_ARTICLES')")
    List<ArticleDto> articles() {
        return articleService.getAllArticles();
    }


    @GetMapping("{id}")
    @PreAuthorize("hasAuthority('GET_ARTICLE_BY_IDENTITY')")
    ArticleDto articleById(@PathVariable(value = "id") Long id) {
        return articleService.getArticleById(id);
    }

    @PostMapping("")
    @PreAuthorize("hasAuthority('CREATE_ARTICLE')")
    public ResponseEntity<AddArticleResponse> createCustomer(@RequestBody @Valid AddArticleRequest dto) {
        return new ResponseEntity<>(articleService.createArticle(dto), HttpStatus.CREATED);
    }

    @PutMapping("{id}")
    @PreAuthorize("hasAuthority('UPDATE_ARTICLE')")
    public ResponseEntity<UpdateArticleResponse> updateArticle(@PathVariable Long id, @RequestBody @Valid UpdateArticleRequest dto) {
        return new ResponseEntity<>(articleService.updateArticle(id, dto), HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    @PreAuthorize("hasAuthority('DELETE_ARTICLE')")
    public ResponseEntity<String> deleteArticle(@PathVariable Long id) {
        articleService.deleteArticleById(id);
        return new ResponseEntity<>(String.format("Article with id=%s was removed with success", id), HttpStatus.OK);
    }

    @GetMapping("/search")
    @PreAuthorize("hasAuthority('SEARCH_ARTICLE')")
    public ResponseEntity<Map<String, Object>> getCustomersByIntervalles(@RequestParam Map<String, String> parameters) {
        String description = parameters.get("description");
        Integer size = Integer.parseInt(parameters.get("size"));
        Integer page = Integer.parseInt(parameters.get("page"));

        List<ArticleDto> articles = articleService.findAll(description, page, size);
        Integer articlesNumber = articleService.getAllArticles().size();

        Map<String, Object> result = new HashMap<>();
        result.put("articles", articles);
        result.put("size", articlesNumber);

        return new ResponseEntity<>(result, HttpStatus.OK);

    }
}
