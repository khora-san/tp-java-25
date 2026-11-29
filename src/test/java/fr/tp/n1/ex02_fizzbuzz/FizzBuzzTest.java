package fr.tp.n1.ex02_fizzbuzz;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FizzBuzzTest {

    @Test
    void unNombreQuelconqueResteUnNombre() {
        assertEquals("1", FizzBuzz.valeur(1));
        assertEquals("7", FizzBuzz.valeur(7));
    }

    @Test
    void multipleDe3() {
        assertEquals("Fizz", FizzBuzz.valeur(3));
        assertEquals("Fizz", FizzBuzz.valeur(9));
    }

    @Test
    void multipleDe5() {
        assertEquals("Buzz", FizzBuzz.valeur(5));
        assertEquals("Buzz", FizzBuzz.valeur(20));
    }

    @Test
    void multipleDe3EtDe5() {
        assertEquals("FizzBuzz", FizzBuzz.valeur(15));
        assertEquals("FizzBuzz", FizzBuzz.valeur(45));
    }

    @Test
    void listeJusqua15() {
        List<String> attendu = List.of("1", "2", "Fizz", "4", "Buzz", "Fizz", "7", "8", "Fizz", "Buzz",
                "11", "Fizz", "13", "14", "FizzBuzz");
        assertEquals(attendu, FizzBuzz.jusqua(15));
    }

    @Test
    void listeVidePourZero() {
        assertTrue(FizzBuzz.jusqua(0).isEmpty());
    }
}
