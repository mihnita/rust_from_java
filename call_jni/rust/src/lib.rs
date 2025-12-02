// #![no_std]

use std::boxed::Box;

use jni::objects::JClass;
use jni::objects::JCharArray;
use jni::objects::JString;
use jni::objects::ReleaseMode;

use jni::sys::jint;
use jni::sys::jlong;
use jni::sys::jclass;
use jni::sys::jstring;
use jni::JNIEnv;

use icu::locale::langid;
use icu::segmenter::options::WordBreakOptions;
use icu::segmenter::WordSegmenter;

#[unsafe(no_mangle)]
pub extern "system" fn Java_net_mihainita_callingrust_RustSegmenter_native_1word_1segment_1ca(
    mut env: JNIEnv,
    _class: JClass,
    _locid: jstring,
    bbuf: JCharArray
) -> jint {
  let rel_mode = ReleaseMode::NoCopyBack;
  let rust_str : &[u16]= unsafe { &env.get_array_elements(&bbuf, rel_mode).unwrap() };

  let mut options = WordBreakOptions::default();
  let langid = &langid!("en");
  options.content_locale = Some(langid);
  let segmenter = WordSegmenter::try_new_auto(options).unwrap();

  let breakpoints: Vec<usize> = segmenter
      .as_borrowed()
      .segment_utf16(&rust_str)
      .collect();

  let i32len = breakpoints.len().try_into().unwrap();
  return i32len;
}

// ======================================================

#[unsafe(no_mangle)]
pub extern "system" fn Java_net_mihainita_callingrust_RustSegmenter_native_1word_1segment_1new(
    _env: JNIEnv,
    _class: jclass,
    _locale_id: JString
) -> jlong {

  let langid = &langid!("en");

  let mut options = WordBreakOptions::default();
  options.content_locale = Some(langid);
  let segmenter = WordSegmenter::try_new_auto(options).unwrap();

  let boxa = Box::new(segmenter);
  let ptr = Box::into_raw(boxa);
  let pointer_as_long: i64 = ptr as i64;
  return pointer_as_long;
}

#[unsafe(no_mangle)]
pub extern "system" fn Java_net_mihainita_callingrust_RustSegmenter_native_1word_1segment_1del(
    _env: JNIEnv,
    _class: jclass,
    handle: jlong
) {

  if handle == 0 { return; }

  let ptr: *mut WordSegmenter = handle as *mut WordSegmenter;
  unsafe { let _ = Box::from_raw(ptr); } // Automatically frees the memory
}

#[unsafe(no_mangle)]
pub extern "system" fn Java_net_mihainita_callingrust_RustSegmenter_native_1word_1segment_1use(
    mut env: JNIEnv,
    _class: jclass,
    pointer: jlong,
    bbuf: JCharArray
) -> jint {

  if pointer == 0 { return 0; }

  let rel_mode = ReleaseMode::NoCopyBack;
  let rust_str : &[u16]= unsafe { &env.get_array_elements(&bbuf, rel_mode).unwrap() };

  let segmenter: &mut WordSegmenter = unsafe { &mut *(pointer as *mut WordSegmenter) };
  let breakpoints: Vec<usize> = segmenter
      .as_borrowed()
      .segment_utf16(&rust_str)
      .collect();

  return breakpoints.len().try_into().unwrap();
}
