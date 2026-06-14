package com.example.library.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.library.model.Book;
import com.example.library.repository.BookRepository;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> listAll() {
        return bookRepository.findAll();
    }

    public Book save(Book book) {
        if (book.getQuantity() == null) book.setQuantity(1);
        book.setAvailable(book.getQuantity() > 0);
        return bookRepository.save(book);
    }

    public Book findById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    public Book update(Long id, Book book) {
        Book existing = findById(id);
        if (existing == null) return null;
        existing.setTitle(book.getTitle());
        existing.setAuthor(book.getAuthor());
        existing.setIsbn(book.getIsbn());
        if (book.getQuantity() == null) book.setQuantity(existing.getQuantity());
        existing.setQuantity(book.getQuantity());
        existing.setAvailable(existing.getQuantity() > 0);
        return bookRepository.save(existing);
    }

    public void delete(Long id) {
        bookRepository.deleteById(id);
    }
}
