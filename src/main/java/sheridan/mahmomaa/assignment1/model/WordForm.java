package sheridan.mahmomaa.assignment1.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class WordForm {

    @NotBlank(message = "Input cannot be blank.")
    @Size(min = 1, max = 10, message = "Input must be between 1 and 10 characters.")
    private String word;

    public String getWord() {
        return word;
    }

    public void setWord(String word) {
        this.word = word;
    }
}


