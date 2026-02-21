package com.course.android.week12

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import com.course.android.BaseActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.course.android.databinding.ActivityWeek12Binding

/**
 * WEEK 12: Security and Permissions
 *
 * Runtime Permission flow:
 * 1. Check if permission is already granted (checkSelfPermission)
 * 2. If NOT granted → request it (requestPermissions)
 * 3. Handle user's response (onRequestPermissionsResult)
 */
class Week12Activity : BaseActivity() {

    private lateinit var binding: ActivityWeek12Binding

    // Request code constants — used to identify which permission was requested
    private val CAMERA_REQUEST_CODE = 100
    private val LOCATION_REQUEST_CODE = 101

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWeek12Binding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Week 12 - Permissions"

        // Check current status of permissions
        binding.btnCheckPermissions.setOnClickListener {
            checkAndDisplayPermissions()
        }

        // Request CAMERA permission
        binding.btnRequestCamera.setOnClickListener {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {
                // Already granted!
                Toast.makeText(this, "Camera already granted! 📷", Toast.LENGTH_SHORT).show()
            } else {
                // Request the permission — Android shows the dialog to user
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(Manifest.permission.CAMERA),
                    CAMERA_REQUEST_CODE
                )
            }
        }

        // Request LOCATION permission
        binding.btnRequestLocation.setOnClickListener {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Location already granted! 📍", Toast.LENGTH_SHORT).show()
            } else {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                    LOCATION_REQUEST_CODE
                )
            }
        }
    }

    /**
     * This callback is called when the user responds to the permission dialog.
     * grantResults[0] = PERMISSION_GRANTED or PERMISSION_DENIED
     */
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        when (requestCode) {
            CAMERA_REQUEST_CODE -> {
                if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    Toast.makeText(this, "Camera permission GRANTED! ✅", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Camera permission DENIED ❌", Toast.LENGTH_SHORT).show()
                }
            }
            LOCATION_REQUEST_CODE -> {
                if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    Toast.makeText(this, "Location permission GRANTED! ✅", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Location permission DENIED ❌", Toast.LENGTH_SHORT).show()
                }
            }
        }
        checkAndDisplayPermissions()
    }

    // Helper: check and show current permissions status
    private fun checkAndDisplayPermissions() {
        val cameraStatus = if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
            == PackageManager.PERMISSION_GRANTED) "✅ GRANTED" else "❌ DENIED"

        val locationStatus = if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
            == PackageManager.PERMISSION_GRANTED) "✅ GRANTED" else "❌ DENIED"

        binding.tvPermissionStatus.text =
            "Camera:   $cameraStatus\nLocation: $locationStatus"
    }
}
