package com.example.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "publisher")
public class Publisher extends Person {

    private String country;

    @OneToMany(mappedBy = "publisher", cascade = CascadeType.PERSIST)
    private List<Book> books = new ArrayList<>();

    public Publisher() {}

    public Publisher(String name, String country) {
        super(name);
        this.country = country;
    }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public List<Book> getBooks() { return books; }
    public void setBooks(List<Book> books) { this.books = books; }

    public void addBook(Book book) {
        books.add(book);
        book.setPublisher(this);
    }

    @Override
    public String toString() {
        return "Publisher{id=" + getId() + ", name='" + getName() + "', country='" + country + "'}";
    }
}
