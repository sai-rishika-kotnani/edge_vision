package com.example.edgeviewer

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.SurfaceView
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import org.opencv.android.CameraBridgeViewBase
import org.opencv.android.JavaCameraView
import org.opencv.android.OpenCVLoader
import org.opencv.core.Mat
import kotlin.system.measureTimeMillis

class MainActivity : AppCompatActivity(), CameraBridgeViewBase.CvCameraViewListener2 {

    private lateinit var cameraView: JavaCameraView
    private lateinit var btnToggle: Button
    private lateinit var tvFps: TextView
    private var showEdges = true
    private var lastTs = System.currentTimeMillis()
    private var frameCount = 0

    external fun processFrame(addrInput: Long, addrOutput: Long)
    companion object {
        init { System.loadLibrary("native-lib") }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        cameraView = findViewById(R.id.camera_view)
        cameraView.visibility = SurfaceView.VISIBLE
        cameraView.setCvCameraViewListener(this)

        btnToggle = findViewById(R.id.btn_toggle)
        tvFps = findViewById(R.id.tv_fps)

        btnToggle.setOnClickListener {
            showEdges = !showEdges
        }

        // request camera permission
        if (checkSelfPermission(Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            requestPermissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted: Boolean ->
        if (granted) { cameraView.enableView() }
        else { finish() }
    }

    override fun onResume() {
        super.onResume()
        OpenCVLoader.initDebug()
        cameraView.enableView()
    }

    override fun onPause() {
        super.onPause()
        cameraView.disableView()
    }

    override fun onCameraViewStarted(width: Int, height: Int) {}
    override fun onCameraViewStopped() {}

    override fun onCameraFrame(inputFrame: CameraBridgeViewBase.CvCameraViewFrame): Mat {
        val rgba = inputFrame.rgba()
        val out = Mat()
        val t = measureTimeMillis {
            if (showEdges) {
                processFrame(rgba.nativeObjAddr, out.nativeObjAddr)
            } else {
                // return raw rgba
                rgba.copyTo(out)
            }
        }
        // FPS calculation (smoothed)
        frameCount++
        val now = System.currentTimeMillis()
        if (now - lastTs >= 1000) {
            val fps = frameCount * 1000.0 / (now - lastTs)
            runOnUiThread { tvFps.text = String.format("FPS: %.1f (proc %dms)", fps, t) }
            frameCount = 0
            lastTs = now
        }
        return out
    }
}
