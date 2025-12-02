set ANDROID_NDK_HOME=D:\Apps\android-sdk\ndk\29.0.14206865
cargo ndk -t armeabi-v7a -t arm64-v8a -t x86 -t x86_64 -o ./target/jniLibs build --release
