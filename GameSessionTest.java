import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GameSessionTest {
    private Game sampleGame;
    private GameSession session;

    @BeforeEach
    void setUp() {
        sampleGame = new Multiplayer(
            "Rocket League",
            Genre.SPORTS,
            Platform.PC,
            AgeRating.E,
            6,
            false);
     
        session = new GameSession(sampleGame, 45, "2026-12-18");
    }
    @AfterEach
void tearDown() {
    session = null;
    sampleGame = null;
}
     @Test
    void testGetters() {
        assertEquals(sampleGame, session.getGame());
        assertEquals(45, session.getDurationMinutes());
        assertEquals("2026-12-18", session.getDate());
    }

    @Test
    void testToString() {
        String expected = "Date: 2026-12-18 | Game: Rocket League | Duration: 45 mins";
        assertEquals(expected, session.toString());
    }
}



