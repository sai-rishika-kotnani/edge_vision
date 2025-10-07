#include <jni.h>
#include <android/log.h>
#include <opencv2/imgproc.hpp>
#include <opencv2/core.hpp>

using namespace cv;
#define TAG "NativeEdge"
#define LOGD(...) __android_log_print(ANDROID_LOG_DEBUG, TAG, __VA_ARGS__)

extern "C" JNIEXPORT void JNICALL
Java_com_example_edgeviewer_MainActivity_processFrame(JNIEnv *env, jobject /* this */,
                                                     jlong addrInput, jlong addrOutput) {
    try {
        Mat &input = *(Mat *)addrInput;
        Mat &output = *(Mat *)addrOutput;
        if (input.empty()) return;
        Mat gray;
        cvtColor(input, gray, COLOR_RGBA2GRAY);
        Mat edges;
        Canny(gray, edges, 80, 150);
        // convert edges to RGBA for Java display
        Mat edges_rgba;
        cvtColor(edges, edges_rgba, COLOR_GRAY2RGBA);
        edges_rgba.copyTo(output);
    } catch (const std::exception &e) {
        LOGD("Exception: %s", e.what());
    }
}
