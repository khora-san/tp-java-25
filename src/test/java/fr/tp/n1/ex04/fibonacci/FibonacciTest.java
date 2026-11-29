package fr.tp.n1.ex04.fibonacci;

import fr.tp.n1.ex04_fibonacci.Fibonacci;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

class FibonacciTest {

    @Test
    void premiersTermes() {
        assertEquals(0, Fibonacci.terme(0));
        assertEquals(1, Fibonacci.terme(1));
        assertEquals(1, Fibonacci.terme(2));
        assertEquals(2, Fibonacci.terme(3));
        assertEquals(55, Fibonacci.terme(10));
    }

    @Test
    void grandTerme() {
        assertEquals(12_586_269_025L, Fibonacci.terme(94));
    }

    @Test
    void termeNegatifRefuse() {
        assertThrows(IllegalArgumentException.class, () -> Fibonacci.terme(-1));
    }

    @Test
    void tableauDesPremiersTermes() {
        assertArrayEquals(new long[]{0, 1, 1, 2, 3, 5, 8, 13}, Fibonacci.premiers(8));
        assertArrayEquals(new long[]{}, Fibonacci.premiers(0));
        assertArrayEquals(new long[]{0}, Fibonacci.premiers(1));
    }
}
