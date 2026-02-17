import org.example.Main;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void shouldReturnChild() {
        assertEquals("ребенок", Main.getAgeCategory(5));
        assertEquals("ребенок", Main.getAgeCategory(17));
    }

    @Test
    void shouldReturnAdult() {
        assertEquals("взрослый", Main.getAgeCategory(18));
        assertEquals("взрослый", Main.getAgeCategory(35));
        assertEquals("взрослый", Main.getAgeCategory(59));
    }

    @Test
    void shouldReturnPensioner() {
        assertEquals("пенсионер", Main.getAgeCategory(60));
        assertEquals("пенсионер", Main.getAgeCategory(80));
    }

    @Test
    void shouldHandleNegativeAge() {
        assertEquals("Некорректный возраст", Main.getAgeCategory(-1));
    }
}
