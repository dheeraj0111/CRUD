package com.example.book.Controller;

import com.example.book.Entity.Book;
import com.example.book.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/book")
public class BookController {

    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }


    @PostMapping("/addBook")
    public ResponseEntity<Book> addBook(@RequestBody Book book){
        Book savedBook = bookService.addBook(book);
        return ResponseEntity.ok(savedBook);
    }

    @GetMapping("/getBook/{bookName}")
    public ResponseEntity<Book> getBookByName(@PathVariable("bookName") String name){
        Book bookByName = bookService.getBookbyName(name);
        return ResponseEntity.ok(bookByName);
    }

    @PutMapping("/updateBook/")
    public ResponseEntity<Book> updateBook(@RequestBody Book book){
        Book updatedBook = bookService.updateBook(book);
        return ResponseEntity.ok(updatedBook);
    }


    @DeleteMapping("/deleteBook/{bookName}")
    public ResponseEntity<Book> deleteBookByName(@PathVariable("bookName") String name){
        bookService.deleteBookByName(name);
        return ResponseEntity.ok().build();
    }
 }
