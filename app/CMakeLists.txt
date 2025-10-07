cmake_minimum_required(VERSION 3.10.2)
project("edgeviewer")

# Find OpenCV - user should edit OPENCV_ANDROID_SDK path or import openCVLibrary module
# If you imported the OpenCV Android SDK as a module, you may instead link with its libraries.
# Here we attempt a simple include; adjust according to your environment.
find_library(log-lib log)

add_library(native-lib SHARED
            src/main/cpp/native-lib.cpp
            src/main/cpp/edge_processor.cpp)

# If using OpenCV Android SDK and have OpenCVConfig.cmake available:
# find_package(OpenCV REQUIRED)
# include_directories(${OpenCV_INCLUDE_DIRS})
# target_link_libraries(native-lib ${OpenCV_LIBS} ${log-lib} android GLESv2)

# Otherwise, link only log for now; update when integrating OpenCV binaries.
target_link_libraries(native-lib ${log-lib})
