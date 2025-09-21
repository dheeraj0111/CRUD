package com.example.book.Repository;

import com.example.book.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

public interface BookRepository extends JpaRepository<Book,Integer> {

    public Book getBookBytitle(String title);

    @Transactional
    public void deleteBytitle(String title);
}
