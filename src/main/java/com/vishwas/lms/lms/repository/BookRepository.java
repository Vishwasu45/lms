package com.vishwas.lms.lms.repository;

import com.vishwas.lms.lms.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}
