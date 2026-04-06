package com.example.libraryapp.repo;

import com.example.libraryapp.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

// JPA has built in methods to save and find.
public interface BookRepo extends JpaRepository<Book, Long> {

    void deleteBookById(Long id);
    Book findBookById(Long id);


}
