package sheridan.mahmomaa.assignment1.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import sheridan.mahmomaa.assignment1.model.WordForm;
import sheridan.mahmomaa.assignment1.service.WordBlocksService;

@Controller
public class WordController {

    private final WordBlocksService service;

    public WordController(WordBlocksService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("wordForm", new WordForm());
        model.addAttribute("images", null);
        return "index";
    }

    @PostMapping("/process")
    public String process(
            @Valid @ModelAttribute("wordForm") WordForm form,
            BindingResult result,
            Model model
    ) {
        if (result.hasErrors()) {
            model.addAttribute("images", null);
            return "index";
        }

        String normalized = service.normalizeInput(form.getWord());
        model.addAttribute("images", service.mapToImages(normalized));
        return "index";
    }

    @GetMapping("/reset")
    public String reset() {
        return "redirect:/";
    }
}
