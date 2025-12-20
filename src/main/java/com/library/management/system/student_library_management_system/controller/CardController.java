package com.library.management.system.student_library_management_system.controller;

import com.library.management.system.student_library_management_system.model.Card;
import com.library.management.system.student_library_management_system.service.CardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/card/apis")
public class CardController {

    @Autowired
    private CardService cardService;

    // FIND CARD BY ID
    @GetMapping("/findById/{id}")
    public Card findCardById(@PathVariable int id) {
        return cardService.findCardById(id);
    }
}
