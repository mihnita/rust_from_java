del ..\java\rust_lib.dll 
cargo build --release
xcopy target\release\rust_lib.dll  ..\java\
