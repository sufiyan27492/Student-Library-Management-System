package com.library.management.system.student_library_management_system.service;

import com.library.management.system.student_library_management_system.model.Card;
import com.library.management.system.student_library_management_system.repository.CardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CardService {

    @Autowired
    private CardRepository cardRepository;

    public Card findCardById(int id) {
        return cardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Card not found"));
    }

    public String saveCard(Card card) {
        cardRepository.save(card);
        return "Card saved successfully";
    }
}
