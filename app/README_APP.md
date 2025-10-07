App-specific quick notes:

- OpenCV: Download Android SDK and import as module 'openCVLibrary' or place native libs under app/src/main/jniLibs/<abi>/.
- Ensure the CMakeLists.txt is adjusted to link OpenCV libs. Example:
    find_package(OpenCV REQUIRED PATHS /path/to/OpenCV-android-sdk/sdk/native/jni)
    include_directories(${OpenCV_INCLUDE_DIRS})
    target_link_libraries(native-lib ${OpenCV_LIBS} log android GLESv2)

- MainActivity uses JavaCameraView (OpenCV's view). The OpenCV ORB/Native libs must be present for JavaCameraView to work correctly.
