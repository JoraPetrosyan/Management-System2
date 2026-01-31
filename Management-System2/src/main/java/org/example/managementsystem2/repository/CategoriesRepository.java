package org.example.managementsystem2.repository;

import org.example.managementsystem2.model.Book;
import org.example.managementsystem2.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoriesRepository extends JpaRepository<Category,Integer> {

}
