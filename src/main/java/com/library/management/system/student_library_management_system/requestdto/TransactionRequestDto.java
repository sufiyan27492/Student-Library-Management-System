package com.library.management.system.student_library_management_system.requestdto;

import com.library.management.system.student_library_management_system.enums.TransactionType;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public class TransactionRequestDto {

    private String dueDate;
    private TransactionType TransactionType;

    private int bookId;
    private int cardId;

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public TransactionType getTransactionType() {
        return TransactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        TransactionType = transactionType;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public int getCardId() {
        return cardId;
    }

    public void setCardId(int cardId) {
        this.cardId = cardId;
    }
}
