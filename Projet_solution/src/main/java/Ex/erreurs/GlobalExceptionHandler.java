package Ex.erreurs;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CampusNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleCampusNotFound(
            CampusNotFoundException ex,
            Model model) {

        model.addAttribute("message", ex.getMessage());

        return "afficheCampusNotFound";
    }
}