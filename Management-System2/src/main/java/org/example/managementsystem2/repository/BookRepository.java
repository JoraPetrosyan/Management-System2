package org.example.managementsystem2.repository;

import org.example.managementsystem2.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Integer> {
    List<Book> findByCategory_Id(Integer categoryId);
    List<Book> searchByTitleOrAuthor(String title, String author);

}
