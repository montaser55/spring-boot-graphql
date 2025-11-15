package com.pm.springbootgraphql.model;

import org.springframework.graphql.data.method.annotation.Argument;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public record Author(Integer id,
                     String name) {

    public static List<Author> authors = Arrays.asList(
            new Author(1, "Stefan Zweig"),
            new Author(2,"Hermann Hesse")
    );

    public static Optional<Author> getAuthorById(Integer id){
        return authors.stream()
                .filter(author -> author.id.equals(id))
                .findFirst();
    }
}
