package com.bookstore.controller;

import com.bookstore.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
@RequestMapping("/books")
public class BookController {

    private List<Book> getData() {
        List<Book> list = new ArrayList<>();
        list.add(new Book(1, "Java Core", "Nguyen A", 200000));
        list.add(new Book(2, "Spring MVC", "Tran B", 350000));
        list.add(new Book(3, "ReactJS", "Le C", 150000));
        list.add(new Book(4, "NodeJS", "Pham D", 400000));
        return list;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("books", getData());
        model.addAttribute("title", "Danh sách sách");
        return "books";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable("id") int id, Model model) {
        Book book = getData().stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);

        model.addAttribute("book", book);
        model.addAttribute("title", "Chi tiết sách");
        return "book-detail";
    }
}