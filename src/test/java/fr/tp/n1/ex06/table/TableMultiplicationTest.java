package fr.tp.n1.ex06.table;

import fr.tp.n1.ex06_table.TableMultiplication;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TableMultiplicationTest {

    @Test
    void tableDe7() {
        String attendu = """
                1 x 7 = 7
                2 x 7 = 14
                3 x 7 = 21
                4 x 7 = 28
                5 x 7 = 35
                6 x 7 = 42
                7 x 7 = 49
                8 x 7 = 56
                9 x 7 = 63
                10 x 7 = 70""";
        assertEquals(attendu, TableMultiplication.table(7));
    }

    @Test
    void tableDe0() {
        assertTrue(TableMultiplication.table(0).startsWith("1 x 0 = 0\n2 x 0 = 0"));
        assertEquals(10, TableMultiplication.table(0).lines().count());
    }
}
