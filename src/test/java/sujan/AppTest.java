package sujan;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {
    @Test
    void greetWorks() {
        assertEquals("Hello, Sujan! Built by Jenkins.", App.greet("Sujan"));
    }
}