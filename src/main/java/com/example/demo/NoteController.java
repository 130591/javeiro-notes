package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
public class NoteController {
  private final NoteRepository repository;

  public NoteController(NoteRepository repository) {
    this.repository = repository;
  }

  @GetMapping("/")
  public String index(Model model) {
    model.addAttribute("notes", repository.findAll());
    model.addAttribute("note", new Note());
    return "index";
  }

  @PostMapping("/notes")
  public String create(
    @RequestParam("content") String content, 
    @RequestParam("title") String title, 
    RedirectAttributes redirectAttributes) {
    if (content != null && !content.isBlank()) {
      Note note = new Note();
      note.setContent(content);
      repository.save(note);
      redirectAttributes.addFlashAttribute("success", "Nota criada!");
    } else {
      redirectAttributes.addFlashAttribute("error", "O conteúdo não pode ser vazio.");
    }
    return "redirect:/";
  }

  @PostMapping("/notes/{id}")
  public String delete(@PathVariable Long id, @RequestParam(value = "_method", required = false) String method, RedirectAttributes redirectAttributes) {
    if ("delete".equalsIgnoreCase(method)) {
      repository.deleteById(id);
      redirectAttributes.addFlashAttribute("success", "Nota removida.");
    }
    return "redirect:/";
  }
}
