package com.example.library.controller;

import com.example.library.model.Book;
import com.example.library.model.Loan;
import com.example.library.service.BookService;
import com.example.library.service.LoanService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/loans")
public class LoanController {
    private final LoanService loanService;
    private final BookService bookService;

    public LoanController(LoanService loanService, BookService bookService) {
        this.loanService = loanService;
        this.bookService = bookService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("loans", loanService.activeLoans());
        return "loans/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("books", bookService.listAll().stream().filter(Book::isAvailable).toList());
        model.addAttribute("loan", new Loan());
        return "loans/form";
    }

    @PostMapping
    public String lend(@RequestParam Long bookId, @RequestParam String borrower, @RequestParam(defaultValue = "14") int days) {
        loanService.lendBook(bookId, borrower, days);
        return "redirect:/loans";
    }

    @GetMapping("/return/{id}")
    public String ret(@PathVariable Long id) {
        loanService.returnBook(id);
        return "redirect:/loans";
    }
}
