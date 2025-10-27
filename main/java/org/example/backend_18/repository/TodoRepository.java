package org.example.backend_18.repository;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.example.backend_18.entity.Status;
import org.example.backend_18.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository

public interface TodoRepository extends JpaRepository<Todo, Long> {


    List<Todo> findAllByStatus(Status status);



}
