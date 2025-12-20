package com.library.management.system.student_library_management_system.controller;

import com.library.management.system.student_library_management_system.model.Book;
import com.library.management.system.student_library_management_system.requestdto.BookRequestDto;
import com.library.management.system.student_library_management_system.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/book/apis")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping(value = "/save", consumes = "application/json")
    public String saveBook(@RequestBody BookRequestDto dto) {
        return bookService.addBook(dto);
    }

    @GetMapping("/findById/{id}")
    public Book findBookById(@PathVariable int id) {
        return bookService.findBookById(id);
    }
}
