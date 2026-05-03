package ma.formations.rest;

import ma.formations.rest.dtos.article.AddArticleRequest;
import ma.formations.rest.dtos.customer.AddCustomerRequest;
import ma.formations.rest.dtos.user.PermissionVo;
import ma.formations.rest.dtos.user.RoleVo;
import ma.formations.rest.dtos.user.UserVo;
import ma.formations.rest.enums.Permisssions;
import ma.formations.rest.enums.Roles;
import ma.formations.rest.service.article.IArticleService;
import ma.formations.rest.service.customer.ICustomerService;
import ma.formations.rest.service.user.IUserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class MainApplication {
    public static void main(String[] args) {
        SpringApplication.run(MainApplication.class, args);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    CommandLineRunner initDataBase(ICustomerService customerService, IUserService userService, IArticleService articleService) {

        return args -> {
            customerService.createCustomer(AddCustomerRequest.builder().
                    username("user_1").
                    identityRef("A100").
                    firstname("FIRST_NAME_1").
                    lastname("LAST_NAME_1").
                    build());

            customerService.createCustomer(AddCustomerRequest.builder().
                    username("user_2").
                    identityRef("A200").
                    firstname("FIRST_NAME_2").
                    lastname("LAST_NAME_2").
                    build());

            customerService.createCustomer(AddCustomerRequest.builder().
                    username("user_3").
                    identityRef("A300").
                    firstname("FIRST_NAME_3").
                    lastname("LAST_NAME_3").
                    build());

            customerService.createCustomer(AddCustomerRequest.builder().
                    username("user_4").
                    identityRef("A400").
                    firstname("FIRST_NAME_4").
                    lastname("LAST_NAME_4").
                    build());

            articleService.createArticle(AddArticleRequest.builder().description("pc modele x").price(10000d).quantity(50d).build());
            articleService.createArticle(AddArticleRequest.builder().description("pc modele y").price(2000d).quantity(55d).build());
            articleService.createArticle(AddArticleRequest.builder().description("pc modele z").price(15000d).quantity(77d).build());
            articleService.createArticle(AddArticleRequest.builder().description("pc modele s").price(20000d).quantity(13d).build());

            articleService.createArticle(AddArticleRequest.builder().description("camera modele x").price(800d).quantity(50d).build());
            articleService.createArticle(AddArticleRequest.builder().description("camera modele y").price(2500d).quantity(55d).build());
            articleService.createArticle(AddArticleRequest.builder().description("camera modele z").price(15000d).quantity(77d).build());
            articleService.createArticle(AddArticleRequest.builder().description("camera modele s").price(20000d).quantity(13d).build());

            articleService.createArticle(AddArticleRequest.builder().description("souris modele x").price(500d).quantity(12d).build());
            articleService.createArticle(AddArticleRequest.builder().description("souris modele y").price(300d).quantity(10d).build());
            articleService.createArticle(AddArticleRequest.builder().description("souris modele z").price(150d).quantity(98d).build());
            articleService.createArticle(AddArticleRequest.builder().description("souris modele s").price(1500d).quantity(7d).build());


            Arrays.stream(Permisssions.values()).toList().forEach(permisssions ->
                    userService.save(PermissionVo.builder().authority(permisssions.name()).build()));

            RoleVo roleAdmin = RoleVo.builder().
                    authority(Roles.ROLE_ADMIN.name()).
                    authorities(List.of(
                            userService.getPermissionByName(Permisssions.GET_ALL_ARTICLES.name()),
                            userService.getPermissionByName(Permisssions.GET_ARTICLE_BY_IDENTITY.name()),
                            userService.getPermissionByName(Permisssions.CREATE_ARTICLE.name()),
                            userService.getPermissionByName(Permisssions.UPDATE_ARTICLE.name()),
                            userService.getPermissionByName(Permisssions.DELETE_ARTICLE.name()),
                            userService.getPermissionByName(Permisssions.SEARCH_ARTICLE.name()))).build();

            RoleVo roleClient = RoleVo.builder().
                    authority(Roles.ROLE_CLIENT.name()).
                    authorities(List.of(
                            userService.getPermissionByName(Permisssions.GET_ALL_ARTICLES.name()),
                            userService.getPermissionByName(Permisssions.GET_ARTICLE_BY_IDENTITY.name()),
                            userService.getPermissionByName(Permisssions.SEARCH_ARTICLE.name()))).build();

            userService.save(roleAdmin);
            userService.save(roleClient);

            UserVo admin = UserVo.builder().
                    username("admin").
                    password("admin").
                    accountNonExpired(true).
                    accountNonLocked(true).
                    enabled(true).
                    credentialsNonExpired(true).
                    authorities(List.of(roleAdmin)).
                    build();

            UserVo client = UserVo.builder().
                    username("client").
                    password("client").
                    accountNonExpired(true).
                    accountNonLocked(true).
                    enabled(true).
                    credentialsNonExpired(true).
                    authorities(List.of(roleClient)).
                    build();

            userService.save(admin);
            userService.save(client);
        };
    }
}
