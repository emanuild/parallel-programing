package bg.tu.pp.phasers.dto;

import org.junit.Test;
import static org.junit.Assert.*;

public class PlayerTest {

    @Test
    public void testConstructorWithName() {
        Player player = new Player("John");
        assertEquals("John", player.getName());
    }

    @Test
    public void testGetName() {
        Player player = new Player("Alice");
        assertEquals("Alice", player.getName());
    }

    @Test
    public void testSetName() {
        Player player = new Player("Bob");
        player.setName("Charlie");
        assertEquals("Charlie", player.getName());
    }

    @Test
    public void testSetNameToNull() {
        Player player = new Player("Test");
        player.setName(null);
        assertNull(player.getName());
    }
}