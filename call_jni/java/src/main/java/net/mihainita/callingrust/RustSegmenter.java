package net.mihainita.callingrust;

// import android.icu.text.BreakIterator;

import java.util.Locale;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.StandardCharsets;

public class RustSegmenter implements AutoCloseable {
    static {
        System.loadLibrary("rust_lib");
    }

//    private final long rust_segmenter;

//    private RustSegmenter(int kind, Locale locale) {
//        rust_segmenter = native_open_segmenter(kind, locale.toLanguageTag());
//    }

//    static RustSegmenter getWordInstance(Locale locale) {
//        return new RustSegmenter(BreakIterator.KIND_WORD, locale);
//    }

//    int[] segments(String text) {
//        return native_segment(rust_segmenter, text);
//    }

//    void closeHandle() {
//        native_close_segmenter(rust_segmenter);
//    }

    public static long segments(String localeId, String text) {
        return native_word_segment_ca(localeId, text.toCharArray()); // char[]
    }

    private static native long native_word_segment_ca(String localeId, char[] cbuf);

// ==================================================================

    // Reuse segmenter
    private final long pointer;

    public RustSegmenter(String localeId) {
        pointer = native_word_segment_new(localeId);
    }

    public int wordCount(String text) {
        return native_word_segment_use(pointer, text.toCharArray());
    }

    public void close() {
        native_word_segment_del(pointer);
    }

    private static native long native_word_segment_new(String localeId);
    private static native void native_word_segment_del(long pointer);
    private static native int native_word_segment_use(long pointer, char[] cbuf);
}
