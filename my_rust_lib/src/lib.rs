// #![no_std]

use jni::objects::{JClass, JString};
use jni::sys::jstring;
use jni::sys::jint;
use jni::JNIEnv;

#[unsafe(no_mangle)]
pub extern "system" fn Java_net_mihainita_callingrust_HelloWorld_hello(
    env: JNIEnv,
    _class: JClass,
    name: JString,
) -> jstring {
    let input: String = env.get_string(name).unwrap().into(); // comment this out for "no_std"
    let greeting = format!("Hello, {input}!"); // comment this out for "no_std"
    // let greeting = "Hello, world!"; // uncomment this for "no_std"
    let output = env.new_string(greeting).unwrap();
    output.into_inner()
}

#[unsafe(no_mangle)]
pub extern "system" fn Java_net_mihainita_callingrust_HelloWorld_add(
    _env: JNIEnv,
    _class: JClass,
    a: jint, b: jint,
) -> jint {
    a + b
}