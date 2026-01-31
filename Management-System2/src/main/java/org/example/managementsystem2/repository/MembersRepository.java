package org.example.managementsystem2.repository;

import org.example.managementsystem2.model.Book;
import org.example.managementsystem2.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MembersRepository extends JpaRepository<Member,Integer> {
}
