package com.angelmartinezcastrojs_dev.books_api.repository;

import com.angelmartinezcastrojs_dev.books_api.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

}
