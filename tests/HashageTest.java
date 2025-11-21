import tp04.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.LinkedList;

import static org.junit.jupiter.api.Assertions.*;

public class HashageTest {
    Hashage hash;

    @BeforeEach
    void setup() {
        hash = new Chainage();
    }

    @Test
    void isEmpty_a_la_creation() {
        assertTrue(hash.isEmpty());
    }

    @Test
    void isEmpty_apres_ajout() {
        hash.add("hello");
        assertFalse(hash.isEmpty());
    }

    @Test
    void add_element() {
        assertTrue(hash.add("hello"));
    }

    @Test
    void add_avec_collisions() {
        assertTrue(hash.add("hello"));
        assertTrue(hash.add("hello"));
    }

    @Test
    void size_sans_collisions() {
        hash.add("hello");
        hash.add("good bye");
        assertEquals(2, hash.size());
    }

    @Test
    void size_avec_collisions() {
        hash.add("hello");
        hash.add("hello");
        assertEquals(2, hash.size());
    }

    @Test
    void add_surcharge() {
        for (int i = 0; i < Chainage.DEFAULT_LENGTH+10; i++) {
            hash.add("hello"+i);
        }
        assertEquals(Chainage.DEFAULT_LENGTH+10, hash.size());
    }

    @Test
    void clear() {
        add_surcharge();
        hash.clear();
        assertEquals(0, hash.size());
    }

    @Test
    void contains() {
        hash.add("hello");
        assertTrue(hash.contains("hello"));
    }

    @Test
    void contain_false() {
        assertFalse(hash.contains("hello"));
        hash.add("good bye");
        assertFalse(hash.contains("hello"));
    }

    @Test
    void contain_plein_elements() {
        add_surcharge();
        assertTrue(hash.contains("hello1"));
        assertTrue(hash.contains("hello10"));
    }

    @Test
    void remove() {
        hash.add("hello");
        assertTrue(hash.remove("hello"));
        assertFalse(hash.contains("hello"));
    }

    @Test
    void toString_test() {
        add_surcharge();
        System.out.println(hash);
    }
}
