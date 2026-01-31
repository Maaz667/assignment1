package sheridan.mahmomaa.assignment1.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class WordBlocksService {

    public String normalizeInput(String input) {
        if (input == null) return "";

        StringBuilder sb = new StringBuilder();
        for (char c : input.toCharArray()) {
            if (Character.isLetter(c)) {
                sb.append(Character.toUpperCase(c));
            } else {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public List<String> mapToImages(String normalized) {
        List<String> list = new ArrayList<>();
        for (char c : normalized.toCharArray()) {
            if (c == ' ') {
                list.add(null);
            } else {
                list.add("block_" + Character.toLowerCase(c) + ".png");
            }
        }
        return list;
    }
}
