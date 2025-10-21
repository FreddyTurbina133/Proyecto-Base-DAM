
package com.example.mangashop.ui
import android.content.Intent; import android.os.Bundle; import android.widget.*; import androidx.appcompat.app.AppCompatActivity; import androidx.lifecycle.lifecycleScope
import com.example.mangashop.R; import com.example.mangashop.data.Manga; import com.example.mangashop.data.Repository; import kotlinx.coroutines.*
class AdminHomeActivity:AppCompatActivity(){ private val repo by lazy{ Repository(this) }; private var imagePath:String?=null
    override fun onCreate(b:Bundle?){ super.onCreate(b); setContentView(R.layout.activity_admin_home)
        val t=findViewById<EditText>(R.id.etTitulo); val a=findViewById<EditText>(R.id.etAutor); val i=findViewById<EditText>(R.id.etIsbn); val p=findViewById<EditText>(R.id.etPrecio); val s=findViewById<EditText>(R.id.etStock)
        findViewById<Button>(R.id.btnTakePhoto).setOnClickListener{ startActivity(Intent(this, AdminPhotoActivity::class.java)) }
        findViewById<Button>(R.id.btnSave).setOnClickListener{
            val m=Manga(titulo=t.text.toString(), autor=a.text.toString(), isbn=i.text.toString().ifBlank{null}, qrCode=i.text.toString().ifBlank{null}, precio=p.text.toString().toIntOrNull()?:0, stock=s.text.toString().toIntOrNull()?:0, imagenPath=imagePath)
            lifecycleScope.launch{ withContext(Dispatchers.IO){ repo.crear(m) }; Toast.makeText(this@AdminHomeActivity,"Guardado",Toast.LENGTH_SHORT).show() }
        }




    }
}
