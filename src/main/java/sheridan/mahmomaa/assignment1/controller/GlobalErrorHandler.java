package sheridan.mahmomaa.assignment1.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.NoHandlerFoundException;

@ControllerAdvice
public class GlobalErrorHandler {

    @ExceptionHandler(NoHandlerFoundException.class)
    public String notFound(NoHandlerFoundException ex, Model model) {
        model.addAttribute("message", "Page not found.");
        return "error";
    }

    @ExceptionHandler(Exception.class)
    public String general(Exception ex, Model model) {
        model.addAttribute("message", "Something went wrong.");
        return "error";
    }
}
