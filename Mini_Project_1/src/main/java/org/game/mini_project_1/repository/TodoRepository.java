package org.game.mini_project_1.repository;

import org.game.mini_project_1.modal.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo, Long> {
}