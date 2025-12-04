set NDK_VERSION=29.0.14206865
set ANDROID_NDK_HOME=D:\Apps\android-sdk\ndk\%NDK_VERSION%
set OUT_FOLDER=.\target\jniLibs
rem PowerShell
rem $Env:ANDROID_NDK_HOME = "D:\Apps\android-sdk\ndk\29.0.14206865"

cargo ndk -t armeabi-v7a -t arm64-v8a -t x86 -t x86_64 -o %OUT_FOLDER% build --release

rd /q/s ..\app\src\main\jniLibs
xcopy %OUT_FOLDER% ..\app\src\main\jniLibs /E /V /I /Q /H
rem move jniLibs ..\app\jniLibs

rem === Prerequisites
rem https://github.com/bbqsrc/cargo-ndk?tab=readme-ov-file#installing
rem
rem Pre-built:
rem   cargo binstall cargo-ndk
rem Building from source
rem   cargo install cargo-ndk
rem
rem rustup target add \
rem     aarch64-linux-android \
rem     armv7-linux-androideabi \
rem     x86_64-linux-android \
rem     i686-linux-android
