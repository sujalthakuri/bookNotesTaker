package com.sujal.books.domain.dto;

import com.sujal.books.domain.entities.BookPriority;
import com.sujal.books.domain.entities.BookStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record BookDTO(UUID id,
                      String title,
                      String description,
                      LocalDateTime dueDate,
                      BookPriority bookPriority,
                      BookStatus bookStatus) {
}
