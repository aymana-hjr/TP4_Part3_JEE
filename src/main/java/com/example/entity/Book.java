package com.example.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "book")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String title;



    // Many-to-One vers Author
    @ManyToOne
    @JoinColumn(name = "author_id")
    private Author author;


    private double price;
    private double discountedPrice;

    // Many books -> one publisher
    @ManyToOne(fetch = FetchType.EAGER) // eager to show publisher quickly; you can change to LAZY for tests
    @JoinColumn(name = "publisher_id")
    private Publisher publisher;

    // Many-to-many with category
    @ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    @JoinTable(
            name = "book_category",
            joinColumns = @JoinColumn(name = "book_id"),
            inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private List<Category> categories = new ArrayList<>();

    // One book -> many reviews
    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Review> reviews = new ArrayList<>();

    public Book() {}

    public Book(String title, String author, double price, double discountedPrice) {
        this.title = title;

        this.price = price;
        this.discountedPrice = discountedPrice;
    }

    // getters / setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }


    public Author getAuthor() { return author; }
    public void setAuthor(Author author) { this.author = author; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public double getDiscountedPrice() { return discountedPrice; }
    public void setDiscountedPrice(double discountedPrice) { this.discountedPrice = discountedPrice; }

    public Publisher getPublisher() { return publisher; }
    public void setPublisher(Publisher publisher) {
        this.publisher = publisher;
        if (publisher != null && !publisher.getBooks().contains(this)) {
            publisher.getBooks().add(this);
        }
    }

    public List<Category> getCategories() { return categories; }
    public void setCategories(List<Category> categories) { this.categories = categories; }

    public void addCategory(Category category) {
        categories.add(category);
        if (!category.getBooks().contains(this)) {
            category.getBooks().add(this);
        }
    }

    public List<Review> getReviews() { return reviews; }
    public void setReviews(List<Review> reviews) { this.reviews = reviews; }

    public void addReview(Review review) {
        reviews.add(review);
        review.setBook(this);
    }

    @Override
    public String toString() {
        return "Book{id=" + id + ", title='" + title + "', author='" + author +
                "', price=" + price + ", discountedPrice=" + discountedPrice + "}";
    }
}
