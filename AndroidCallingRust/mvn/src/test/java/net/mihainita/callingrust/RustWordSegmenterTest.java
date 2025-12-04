package org.unicode.icu4x

import java.util.Scanner
import org.junit.jupiter.api.Test

class RustWordSegmenterTest {
    @Test
    fun testRustWordSegmenter() {
        val maxLoopCount = 100;
        val locale = Locale.fromString("en").getOrThrow()
        val ws = WordSegmenter.createAutoWithContentLocale(locale).getOrThrow()
        var lineCount = 0;
        var wordCount = 0;

        System.err.println("PRESS SOMETHING")
        Thread.sleep(100_000);
        System.err.println("GOT IT")

        val start = System.nanoTime()
		for (i in 0..maxLoopCount) {
            for (line in ResourceDataReader.LINES.orEmpty()) {
                lineCount++
                val seg = ws.segment(line)
                while (true) {
                    val pos = seg.next()
                    if (pos == -1) {
                        break
                    }
                    wordCount++
                }
            }
        }
        val end = System.nanoTime()
        System.out.printf("    Rust (%,d :: %,d) : %,d ns%n", lineCount, wordCount, end - start)
    }
}
