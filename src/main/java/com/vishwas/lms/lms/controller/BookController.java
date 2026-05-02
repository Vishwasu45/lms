package com.vishwas.lms.lms.controller;

import com.vishwas.lms.lms.model.Book;
import com.vishwas.lms.lms.repository.BookRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class BookController {

    private final BookRepository bookRepository;

    public BookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @GetMapping("/")
    public String listBooks(Model model) {
        List<Book> books = bookRepository.findAll();
        model.addAttribute("books", books);
        return "books";
    }

    @GetMapping("/book/new")
    public String showCreateForm(Model model) {
        model.addAttribute("book", new Book());
        return "create_book";
    }

    @PostMapping("/books")
    public String saveBook(Book book) {
        bookRepository.save(book);
        return "redirect:/";
    }
}
