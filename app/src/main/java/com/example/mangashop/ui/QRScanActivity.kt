
package com.example.mangashop.ui
import android.Manifest; import android.content.pm.PackageManager; import android.os.Bundle; import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts; import androidx.appcompat.app.AppCompatActivity
import androidx.camera.core.*; import androidx.camera.lifecycle.ProcessCameraProvider; import androidx.camera.view.PreviewView; import androidx.core.content.ContextCompat
import com.example.mangashop.R; import com.google.mlkit.vision.barcode.BarcodeScanning; import com.google.mlkit.vision.common.InputImage
import java.util.concurrent.Executors
class QRScanActivity:AppCompatActivity(){ private lateinit var preview:PreviewView; private var handled=false
    private val req=registerForActivityResult(ActivityResultContracts.RequestPermission()){ if(it) startCam() else Toast.makeText(this,"Permiso cámara denegado",Toast.LENGTH_LONG).show() }
    override fun onCreate(b:Bundle?){ super.onCreate(b); setContentView(R.layout.activity_qr_scan); preview=findViewById(R.id.previewView)
        if(ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)==PackageManager.PERMISSION_GRANTED) startCam() else req.launch(Manifest.permission.CAMERA) }
    private fun startCam(){ val f=ProcessCameraProvider.getInstance(this); f.addListener({ val p=f.get(); val prev=Preview.Builder().build().also{ it.setSurfaceProvider(preview.surfaceProvider) }
        val an=ImageAnalysis.Builder().build().also{ ia-> ia.setAnalyzer(Executors.newSingleThreadExecutor()){ proxy-> val mi=proxy.image; if(mi!=null && !handled){ val image=InputImage.fromMediaImage(mi, proxy.imageInfo.rotationDegrees)
            BarcodeScanning.getClient().process(image).addOnSuccessListener{ codes-> val v=codes.firstOrNull()?.rawValue; if(v!=null && !handled){ handled=true; Toast.makeText(this,"QR: $v",Toast.LENGTH_LONG).show(); finish() } }.addOnCompleteListener{ proxy.close() } } else proxy.close() } }
        p.unbindAll(); p.bindToLifecycle(this, CameraSelector.DEFAULT_BACK_CAMERA, prev, an) }, ContextCompat.getMainExecutor(this)) }
}
