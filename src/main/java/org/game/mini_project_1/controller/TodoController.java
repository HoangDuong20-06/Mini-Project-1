package org.game.mini_project_1.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.game.mini_project_1.modal.Todo;
import org.game.mini_project_1.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/list")
public class TodoController {

    @Autowired
    private TodoRepository todoRepository;
    @GetMapping
    public String listTodos(Model model, HttpSession session,
                            @RequestParam(value = "owner", required = false) String owner) {
        if (owner != null && !owner.isEmpty()) {
            session.setAttribute("ownerName", owner);
        }
        String ownerName = (String) session.getAttribute("ownerName");
        model.addAttribute("owner", ownerName != null ? ownerName : "Guest");
        model.addAttribute("todos", todoRepository.findAll());
        if (!model.containsAttribute("todo")) {
            Todo newTodo = new Todo();
            newTodo.setStatus("PENDING");
            model.addAttribute("todo", newTodo);
        }
        return "todo-list";
    }
    @GetMapping("/edit/{id}")
    public String editTodo(@PathVariable("id") Long id, RedirectAttributes redirectAttributes, Model model) {
        Todo todo = todoRepository.findById(id).orElse(null);
        if (todo == null) {
            redirectAttributes.addFlashAttribute("message", "Không tìm thấy công việc!");
            return "redirect:/list";
        }
        model.addAttribute("todo", todo);
        model.addAttribute("todos", todoRepository.findAll());
        return "todo-list";
    }
    @GetMapping("/delete/{id}")
    public String deleteTodo(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        if (todoRepository.existsById(id)) {
            todoRepository.deleteById(id);
            redirectAttributes.addFlashAttribute("message", "Xóa thành công!");
        } else {
            redirectAttributes.addFlashAttribute("message", "Công việc không tồn tại!");
        }
        return "redirect:/list";
    }

    @PostMapping("/save")
    public String saveTodo(@Valid @ModelAttribute("todo") Todo todo, BindingResult result, Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("todos", todoRepository.findAll());
            return "todo-list";
        }
        todoRepository.save(todo);
        redirectAttributes.addFlashAttribute("message", "Thao tác thành công!");
        return "redirect:/list";
    }
}
