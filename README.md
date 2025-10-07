# edge_vision
Android app capturing camera frames, processed in C++ (OpenCV) via JNI, and rendered with OpenGL ES. Includes a minimal TypeScript web viewer showing a static processed frame. Modular structure: /app (Java/Kotlin), /jni (C++), /gl (OpenGL), /web (TS). Supports edge detection, FPS display, and toggle between raw/processed feed.
