
package com.example.mangashop.ui
import android.Manifest; import android.content.pm.PackageManager; import android.graphics.*; import android.os.Bundle; import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts; import androidx.appcompat.app.AppCompatActivity
import androidx.camera.core.*; import androidx.camera.lifecycle.ProcessCameraProvider; import androidx.camera.view.PreviewView; import androidx.core.content.ContextCompat
import com.example.mangashop.R; import java.util.concurrent.Executors
class AdminPhotoActivity:AppCompatActivity(){ private lateinit var preview:PreviewView; private var imageCapture:ImageCapture?=null
    private val req=registerForActivityResult(ActivityResultContracts.RequestPermission()){ if(it) startCam() else Toast.makeText(this,"Permiso denegado",Toast.LENGTH_LONG).show() }
    override fun onCreate(b:Bundle?){ super.onCreate(b); setContentView(R.layout.activity_admin_photo); preview=findViewById(R.id.previewView)
        findViewById<Button>(R.id.btnCapture).setOnClickListener{ take() }; findViewById<Button>(R.id.btnOk).setOnClickListener{ finish() }
        if(ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)==PackageManager.PERMISSION_GRANTED) startCam() else req.launch(Manifest.permission.CAMERA)
    }
    private fun startCam(){ val f=ProcessCameraProvider.getInstance(this); f.addListener({ val p=f.get(); val prev=Preview.Builder().build().also{ it.setSurfaceProvider(preview.surfaceProvider) }; imageCapture=ImageCapture.Builder().build(); p.unbindAll(); p.bindToLifecycle(this, CameraSelector.DEFAULT_BACK_CAMERA, prev, imageCapture) }, ContextCompat.getMainExecutor(this)) }
    private fun take(){ val ic=imageCapture?:return; val exec=Executors.newSingleThreadExecutor(); ic.takePicture(exec, object: ImageCapture.OnImageCapturedCallback(){
        override fun onCaptureSuccess(img: ImageProxy){ img.close(); runOnUiThread{ Toast.makeText(this@AdminPhotoActivity,"Foto capturada (demo)",Toast.LENGTH_SHORT).show() } }
        override fun onError(e: ImageCaptureException){ runOnUiThread{ Toast.makeText(this@AdminPhotoActivity,"Error: ${e.message}",Toast.LENGTH_LONG).show() } }
    }) }
}
