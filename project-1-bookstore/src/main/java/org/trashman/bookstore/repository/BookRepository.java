package org.trashman.bookstore.repository;

import org.trashman.bookstore.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository <Book, Long> {

    List<Book> findByGenre(String genre);

    List<Book> findByAuthorContainingIgnoreCase(String author);

}