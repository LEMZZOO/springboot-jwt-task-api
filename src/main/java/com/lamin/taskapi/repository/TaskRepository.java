package com.lamin.taskapi.repository;

import com.lamin.taskapi.model.Task;
import com.lamin.taskapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

// crea automáticamente un repositorio para la entidad Task
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByOwner(User owner);

    //Spring Data JPA genera automáticamente la consulta a partir del nombre del método.
    // Es algo parecido a --> SELECT * FROM task WHERE owner_username = ?
    Optional<Task> findByIdAndOwner(Long id, User owner);
}