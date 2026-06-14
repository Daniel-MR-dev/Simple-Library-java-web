package com.example.library.service;

import com.example.library.model.Book;
import com.example.library.model.Loan;
import com.example.library.repository.BookRepository;
import com.example.library.repository.LoanRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class LoanService {
    private final LoanRepository loanRepository;
    private final BookRepository bookRepository;

    public LoanService(LoanRepository loanRepository, BookRepository bookRepository) {
        this.loanRepository = loanRepository;
        this.bookRepository = bookRepository;
    }

    public List<Loan> activeLoans() {
        return loanRepository.findByReturnedFalse();
    }

    public Loan lendBook(Long bookId, String borrower, int days) {
        Book book = bookRepository.findById(bookId).orElseThrow();
        if (book.getQuantity() == null || book.getQuantity() <= 0) throw new IllegalStateException("Book not available");
        book.setQuantity(book.getQuantity() - 1);
        book.setAvailable(book.getQuantity() > 0);
        bookRepository.save(book);

        Loan loan = new Loan();
        loan.setBook(book);
        loan.setBorrower(borrower);
        loan.setLoanDate(LocalDate.now());
        loan.setDueDate(LocalDate.now().plusDays(days));
        return loanRepository.save(loan);
    }

    public Loan returnBook(Long loanId) {
        Loan loan = loanRepository.findById(loanId).orElseThrow();
        if (loan.isReturned()) return loan;
        loan.setReturned(true);
        Book book = loan.getBook();
        if (book.getQuantity() == null) book.setQuantity(0);
        book.setQuantity(book.getQuantity() + 1);
        book.setAvailable(book.getQuantity() > 0);
        bookRepository.save(book);
        return loanRepository.save(loan);
    }

}
