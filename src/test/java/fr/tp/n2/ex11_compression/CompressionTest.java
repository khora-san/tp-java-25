package fr.tp.n2.ex11_compression;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CompressionTest {

    @Test
    void compresser() {
        assertEquals("a3b1c2", Compression.compresser("aaabcc"));
        assertEquals("a1b1a1", Compression.compresser("aba"));
        assertEquals("z5", Compression.compresser("zzzzz"));
    }

    @Test
    void chaineVide() {
        assertEquals("", Compression.compresser(""));
    }
}
