package com.example.libraryapp.service;

import com.example.libraryapp.model.Book;
import com.example.libraryapp.repo.BookRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class BookService {

    private final BookRepo bookRepo;

    @Autowired
    public BookService(BookRepo bookRepo) {
        this.bookRepo = bookRepo;
    }

    public Book addBook(Book book){
        System.out.println("THIS ENDPOINT GOT HIT!!");
        return bookRepo.save(book);
    }

    public List<Book> findAllBooks(){

        return bookRepo.findAll();
    }

    public Book updateBook(Book book){
        return bookRepo.save(book);
    }

    @Transactional
    public void deleteBook(Long id){
        bookRepo.deleteBookById(id);
    }

    public Book findBookById(Long id){
        return bookRepo.findBookById(id);
    }



}
