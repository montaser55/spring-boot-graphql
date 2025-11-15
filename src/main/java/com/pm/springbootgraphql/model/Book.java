package com.pm.springbootgraphql.model;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public record Book(Integer id,
                   String name,
                   Integer pageCount,
                   Integer authorId) {

    public static List<Book> books= Arrays.asList(
            new Book(1,"Die Welt von gestern", 213, 1),
            new Book(2,"Der Steppenwolf", 56, 2),
            new Book(3,"Die Vermessung der Welt", 303, 2),
            new Book(4,"Schachnovelle", 76, 1)
    );

    public static Optional<Book> getBookById(Integer id){
         return books.stream()
                 .filter(book -> book.id.equals(id))
                 .findFirst();
    }
}
