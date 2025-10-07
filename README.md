# edge_vision
Android app capturing camera frames, processed in C++ (OpenCV) via JNI, and rendered with OpenGL ES. Includes a minimal TypeScript web viewer showing a static processed frame. Modular structure: /app (Java/Kotlin), /jni (C++), /gl (OpenGL), /web (TS). Supports edge detection, FPS display, and toggle between raw/processed feed.

# Features
Android App

Camera Feed: Captures frames using TextureView / SurfaceTexture (Camera1/Camera2).
OpenCV Processing: Edge detection (Canny) and optional grayscale in native C++ via JNI.
OpenGL ES Rendering: Smooth real-time rendering (~10–30 FPS) of processed frames.
Extras: Toggle between raw and processed feed, FPS display.

# Architecture
/app   --> Java/Kotlin: camera capture & UI
/jni   --> C++: OpenCV processing
/gl    --> OpenGL ES renderer
/web   --> TypeScript web viewer

# Flow

Camera frames captured in Android.
Frames sent to JNI C++ for processing.
Processed frames returned or rendered via OpenGL.
Optional static frame shown in web viewer.

# Setup Instructions
Android:-
Clone the repo.
Open in Android Studio.
Ensure NDK & OpenCV are installed.
Sync Gradle & build.
Grant camera permission.
Run on a device or emulator.

<img width="322" height="535" alt="Screenshot 2025-10-07 220635" src="https://github.com/user-attachments/assets/10a52ba4-918f-465e-8ff9-2d2998a48958" />
<img width="321" height="585" alt="Screenshot 2025-10-07 221538" src="https://github.com/user-attachments/assets/e8d58e25-1224-424a-88aa-42f5fe1f9415" />
<img width="329" height="565" alt="Screenshot 2025-10-07 221656" src="https://github.com/user-attachments/assets/cefce976-5834-4953-9901-f1a1b03c065d" />
<img width="322" height="698" alt="Screenshot 2025-10-07 221951" src="https://github.com/user-attachments/assets/a9d3bcb3-91d6-49d5-bf6e-06253cb46f85" />
<img width="327" height="696" alt="Screenshot 2025-10-07 222029" src="https://github.com/user-attachments/assets/78ebb27f-6271-437c-90ea-bf64c8855765" />
<img width="319" height="696" alt="Screenshot 2025-10-07 222059" src="https://github.com/user-attachments/assets/4eef3260-015d-41c9-979f-f68c0cb01ab2" />
<img width="317" height="701" alt="Screenshot 2025-10-07 222152" src="https://github.com/user-attachments/assets/976aef50-6b23-40de-bc82-ee46883f48bd" />
