
package com.example.mangashop.data
import android.content.Context
class Repository(ctx:Context){
    private val db=AppDb.get(ctx); private val users=db.userDao(); private val mangas=db.mangaDao()
    suspend fun login(email:String, pass:String):String{ val u=users.findByEmail(email)?: throw Exception("Usuario no existe"); if(u.password!=pass) throw Exception("Contraseña incorrecta"); return u.role }
    fun observeMangas()=mangas.observeAll()
    suspend fun search(q:String)=mangas.search(q)
    suspend fun byQR(q:String)=mangas.byQR(q)?:throw Exception("No encontrado")
    suspend fun crear(m:Manga)=mangas.insert(m)
}
