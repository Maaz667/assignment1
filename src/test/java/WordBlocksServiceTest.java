import org.junit.jupiter.api.Test;
import sheridan.mahmomaa.assignment1.service.WordBlocksService;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class WordBlocksServiceTest {

    private final WordBlocksService service = new WordBlocksService();

    @Test
    void testNormalizeInput() {
        assertEquals("AB  C ", service.normalizeInput("Ab1 c!"));
    }

    @Test
    void testMapToImages() {
        List<String> images = service.mapToImages("AB ");
        assertEquals("block_a.png", images.get(0));
        assertEquals("block_b.png", images.get(1));
        assertNull(images.get(2));
    }
}
