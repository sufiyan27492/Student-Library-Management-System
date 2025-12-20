package com.library.management.system.student_library_management_system.service;

import com.library.management.system.student_library_management_system.model.Book;
import com.library.management.system.student_library_management_system.model.Card;
import com.library.management.system.student_library_management_system.repository.BookRepository;
import com.library.management.system.student_library_management_system.requestdto.BookRequestDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private CardService cardService;

    // ---------- ADD BOOK ----------
    public String addBook(BookRequestDto dto) {
        try {
            Book book = new Book();
            book.setTitle(dto.getTitle());
            book.setPublisherName(dto.getPublisherName());
            book.setPages(dto.getPages());
            book.setAvailability(dto.isAvailability());
            book.setCategory(dto.getCategory());
            book.setRackNo(dto.getRackNo());

            if (dto.getCardId() > 0) {
                Card card = cardService.findCardById(dto.getCardId());
                book.setCard(card);
            }

            bookRepository.save(book);
            return "Book saved successfully";

        } catch (Exception e) {
            return "Duplicate book not allowed";
        }
    }

    // ---------- FIND BOOK BY ID ----------
    public Book findBookById(int id) {
        return bookRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Book not found with id: " + id));
    }
}
