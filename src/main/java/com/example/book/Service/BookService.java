package com.example.book.Service;

import com.example.book.Entity.Book;
import com.example.book.Repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    @Autowired
    BookRepository bookRepository;
    public Book addBook(Book book) {
       return bookRepository.save(book);
    }

    public Book getBookbyName(String name){
        return bookRepository.getBookBytitle(name);
    }

    public void deleteBookByName(String name){
        bookRepository.deleteBytitle(name);
    }

    public Book updateBook(Book book) {
        return bookRepository.save(book);
    }
}
