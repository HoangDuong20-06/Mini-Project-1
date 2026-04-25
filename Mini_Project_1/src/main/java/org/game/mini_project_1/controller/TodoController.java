package org.game.mini_project_1.controller;

import jakarta.validation.Valid;
import org.game.mini_project_1.modal.Todo;
import org.game.mini_project_1.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping
public class TodoController {

    @Autowired
    private TodoRepository todoRepository;
    @GetMapping("/list")
    public String listTodos(Model model) {
        model.addAttribute("todos", todoRepository.findAll());
        if (!model.containsAttribute("todo")) {
            model.addAttribute("todo", new Todo());
        }
        return "todo-list";
    }
    @PostMapping("/add")
    public String addTodo(@Valid @ModelAttribute("todo") Todo todo,
                          BindingResult result,
                          Model model) {
        if (result.hasErrors()) {
            model.addAttribute("todos", todoRepository.findAll());
            return "todo-list";
        }
        todoRepository.save(todo);
        return "redirect:/list";
    }
}
