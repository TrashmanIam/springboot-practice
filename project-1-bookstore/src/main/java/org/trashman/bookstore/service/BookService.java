package org.trashman.bookstore.service;

import org.trashman.bookstore.dto.BookRequest;
import org.trashman.bookstore.dto.BookResponse;
import org.trashman.bookstore.entity.Book;
import org.trashman.bookstore.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.trashman.bookstore.repository.BookRepository;

import java.util.List;

@Service @RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    public List<BookResponse> findAll(){
        return bookRepository.findAll().stream()
                .map(BookResponse::from).toList();
    }

    public BookResponse findById(Long id){
        return bookRepository.findById(id)
                .map(BookResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found: " + id));
    }

    public BookResponse create(BookRequest bookRequest){
        Book book = Book.builder()
                .title(bookRequest.title())
                .author(bookRequest.author())
                .price(bookRequest.price())
                .genre(bookRequest.genre())
                .build();
        return BookResponse.from(bookRepository.save(book));
    }

    public BookResponse update(Long id, BookRequest bookRequest){
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found: " + id));

        book.setTitle(bookRequest.title());
        book.setAuthor(bookRequest.author());
        book.setPrice(bookRequest.price());
        book.setGenre(bookRequest.genre());
        return BookResponse.from(bookRepository.save(book));
    }

    public void delete(Long id) {
        if (!bookRepository.existsById(id)) throw new ResourceNotFoundException("Book not found: " + id);
        bookRepository.deleteById(id);
    }

}
