package com.sujal.books.domain.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "book_list")
public class BookList {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "description")
    private String description;

    @OneToMany(mappedBy = "bookList", cascade = { CascadeType.REMOVE, CascadeType.PERSIST})
    private List<Book> book;

    @Column(name = "created", nullable = false)
    private LocalDateTime created;

    @Column(name = "updated", nullable = false)
    private LocalDateTime updated;

    public BookList() {
    }

    public BookList(UUID id, String title, String description, List<Book> book, LocalDateTime created, LocalDateTime updated) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.book = book;
        this.created = created;
        this.updated = updated;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Book> getBook() {
        return book;
    }

    public void setBook(List<Book> book) {
        this.book = book;
    }

    public LocalDateTime getCreated() {
        return created;
    }

    public void setCreated(LocalDateTime created) {
        this.created = created;
    }

    public LocalDateTime getUpdated() {
        return updated;
    }

    public void setUpdated(LocalDateTime updated) {
        this.updated = updated;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BookList bookList = (BookList) o;
        return Objects.equals(id, bookList.id) && Objects.equals(title, bookList.title) && Objects.equals(description, bookList.description) && Objects.equals(book, bookList.book) && Objects.equals(created, bookList.created) && Objects.equals(updated, bookList.updated);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, description, book, created, updated);
    }

    @Override
    public String toString() {
        return "BookList{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", book=" + book +
                ", created=" + created +
                ", updated=" + updated +
                '}';
    }
}

