
package com.example.mangashop.ui
import android.content.Intent; import android.os.Bundle; import android.widget.*; import androidx.appcompat.app.AppCompatActivity
import com.example.mangashop.R; import com.example.mangashop.data.Repository
import kotlinx.coroutines.*
class LoginActivity:AppCompatActivity(){ private val repo by lazy{ Repository(this) }; private val scope=MainScope()
    override fun onCreate(b:Bundle?){ super.onCreate(b); setContentView(R.layout.activity_login)
        val e=findViewById<EditText>(R.id.etEmail); val p=findViewById<EditText>(R.id.etPassword)
        findViewById<Button>(R.id.btnLogin).setOnClickListener{ scope.launch{
            try{ val role=withContext(Dispatchers.IO){ repo.login(e.text.toString(), p.text.toString()) }
                startActivity(Intent(this@LoginActivity, if(role=="ADMIN") AdminHomeActivity::class.java else UserHomeActivity::class.java)); finish()
            }catch(ex:Exception){ Toast.makeText(this@LoginActivity, ex.message, Toast.LENGTH_LONG).show() } } }
    }
    override fun onDestroy(){ super.onDestroy(); scope.cancel() }
}
