package net.mihainita.callingrust;

// import android.icu.text.BreakIterator;

import java.util.Locale;

public class RustSegmenter {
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

//    private static native long native_open_segmenter(int kind, String locale);
//    private static native void native_close_segmenter(long segmenterPointer);
//    // private static native int native_next(long segmenterPointer);
//    private static native int[] native_segment(long segmenterPointer, String text);

    public static long segments(String localeId, String text) {
        return native_word_segment(localeId, text);
    }

    private static native long native_word_segment(String localeId, String text);
}
