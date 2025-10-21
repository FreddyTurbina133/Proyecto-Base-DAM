
package com.example.mangashop.ui
import android.content.Intent; import android.os.Bundle; import android.widget.*; import androidx.appcompat.app.AppCompatActivity; import androidx.lifecycle.lifecycleScope
import com.example.mangashop.R; import com.example.mangashop.data.Repository; import kotlinx.coroutines.*
class UserHomeActivity:AppCompatActivity(){ private val repo by lazy{ Repository(this) }
    override fun onCreate(b:Bundle?){ super.onCreate(b); setContentView(R.layout.activity_user_home)
        val list=findViewById<ListView>(R.id.listMangas); val adapter=ArrayAdapter(this, android.R.layout.simple_list_item_1, mutableListOf<String>()); list.adapter=adapter
        val et=findViewById<EditText>(R.id.etSearch); findViewById<Button>(R.id.btnScan).setOnClickListener{ startActivity(Intent(this, QRScanActivity::class.java)) }
        fun load(q:String?){ lifecycleScope.launch{ val items=withContext(Dispatchers.IO){ repo.search(q ?: "") }; adapter.clear(); adapter.addAll(items.map{ "${it.titulo} - $${it.precio}" }); adapter.notifyDataSetChanged() } }
        load(null); et.setOnEditorActionListener{ v,_,_-> load(v.text.toString()); true }
    }
}
