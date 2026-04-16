package org.trashman.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "books")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Book {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NonNull
    private String title;

    @NonNull
    private String author;

    @NonNull
    private Double price;

    private String genre;

}
