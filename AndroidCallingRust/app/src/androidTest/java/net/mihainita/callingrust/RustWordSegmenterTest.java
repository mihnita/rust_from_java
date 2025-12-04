package net.mihainita.callingrust;

import java.util.StringJoiner;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.StandardCharsets;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;

@RunWith(JUnit4.class)
public class RustWordSegmenterTest {
    @Test
    public void testRustWordSegmenter() {
        int lineCount = 0;
        int wordCount = 0;

        long start = System.nanoTime();
        for (String line : ResourceDataReader.LINES) {
            lineCount++;
            wordCount += RustSegmenter.segments("en", line);
        }
        long end = System.nanoTime();

        System.out.printf("    Rust all (%,d :: %,d) : %,d ns%n", lineCount, wordCount, end - start);
    }

    @Test
    public void testRustWordSegmenterPtr() {
        int lineCount = 0;
        int wordCount = 0;

        long start = System.nanoTime();
        try (RustSegmenter rs = new RustSegmenter("en")) {
            for (String line : ResourceDataReader.LINES) {
                lineCount++;
                wordCount += rs.wordCount(line);
            }
        }
        long end = System.nanoTime();

        System.out.printf("    Rust ptr (%,d :: %,d) : %,d ns%n", lineCount, wordCount, end - start);
    }
}
