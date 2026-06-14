package com.example.library.controller;

import com.example.library.model.Loan;
import com.example.library.service.LoanService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanRestController {
    private final LoanService loanService;

    public LoanRestController(LoanService loanService) {
        this.loanService = loanService;
    }

    @GetMapping
    public List<Loan> all() {
        return loanService.activeLoans();
    }

    @PostMapping
    public ResponseEntity<Loan> lend(@RequestParam Long bookId, @RequestParam String borrower, @RequestParam(defaultValue = "14") int days) {
        Loan loan = loanService.lendBook(bookId, borrower, days);
        return ResponseEntity.created(URI.create("/api/loans/" + loan.getId())).body(loan);
    }

    @PostMapping("/return/{id}")
    public ResponseEntity<Loan> ret(@PathVariable Long id) {
        Loan loan = loanService.returnBook(id);
        return ResponseEntity.ok(loan);
    }
}
