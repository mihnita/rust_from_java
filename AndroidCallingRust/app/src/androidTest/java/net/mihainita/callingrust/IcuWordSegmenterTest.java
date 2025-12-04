package net.mihainita.callingrust;

import java.util.Locale;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;

// import com.ibm.icu.text.BreakIterator;
import android.icu.text.BreakIterator;

@RunWith(JUnit4.class)
public class IcuWordSegmenterTest {
    @Test
    public void testIcuWordSegmenterRebuilt() {
        Locale locale = java.util.Locale.forLanguageTag("en-US");
        int lineCount = 0;
        int wordCount = 0;
        long start = System.nanoTime();
        for (String line : ResourceDataReader.LINES) {
            lineCount++;
            BreakIterator bi = BreakIterator.getWordInstance(locale);
            bi.setText(line);
            while (true) {
                int pos = bi.next();
                if (pos == -1) {
                    break;
                }
                wordCount++;
            }
        }
        long end = System.nanoTime();
        System.out.printf("    ICU4J(%,d :: %,d) : %,d ns // rebuilt BreakIterator%n",
        		lineCount, wordCount, end - start);
    }

    @Test
    public void testIcuWordSegmenterReused() {
        Locale locale = java.util.Locale.forLanguageTag("en-US");
        BreakIterator bi = BreakIterator.getWordInstance(locale);
        var lineCount = 0;
        var wordCount = 0;
        long start = System.nanoTime();
        for (String line : ResourceDataReader.LINES) {
            lineCount++;
            bi.setText(line);
            while (true) {
                int pos = bi.next();
                if (pos == -1) {
                    break;
                }
                wordCount++;
            }
        }
        long end = System.nanoTime();
        System.out.printf("    ICU4J(%,d :: %,d) : %,d ns // reused BreakIterator%n",
        		lineCount, wordCount, end - start);
    }
}
