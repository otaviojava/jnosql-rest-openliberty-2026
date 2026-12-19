package com.github.otaviojava.rest.security;

import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RolesAllowed;
import jakarta.data.repository.Delete;
import jakarta.data.repository.Find;
import jakarta.data.repository.Insert;
import jakarta.data.repository.Repository;
import org.eclipse.jnosql.rest.RestPath;
import org.eclipse.jnosql.rest.RestRepository;

import java.util.List;
import java.util.Optional;

@Repository
@RestRepository(path = "/articles")
public interface ArticleRepository {


    @Find
    @PermitAll
    @RestPath("")
    List<Article> findAll();

    @Insert
    @RolesAllowed("EDITOR")
    Article insert(Article article);

    @Find
    @PermitAll
    Optional<Article> findById(String id);

    @Delete
    @RolesAllowed("ADMIN")
    void delete(String id);
}