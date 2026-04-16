package org.trashman.bookstore.dto;

import org.trashman.bookstore.entity.Book;

public record BookResponse(Long id, String title, String author, Double price, String genre) {

    public static BookResponse from(Book book) {
        return new BookResponse(book.getId(), book.getTitle(),
                book.getAuthor(), book.getPrice(), book.getGenre());
    }
}
