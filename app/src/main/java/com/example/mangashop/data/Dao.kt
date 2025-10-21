
package com.example.mangashop.data
import androidx.room.*
import kotlinx.coroutines.flow.Flow
@Dao interface UserDao{ @Query("SELECT * FROM User WHERE email=:email LIMIT 1") suspend fun findByEmail(email:String):User?; @Insert suspend fun insert(u:User) }
@Dao interface MangaDao{
    @Query("SELECT * FROM Manga ORDER BY id DESC") fun observeAll(): Flow<List<Manga>>
    @Query("SELECT * FROM Manga WHERE titulo LIKE '%'||:q||'%' OR autor LIKE '%'||:q||'%' OR isbn LIKE '%'||:q||'%' ORDER BY id DESC") suspend fun search(q:String):List<Manga>
    @Query("SELECT * FROM Manga WHERE qrCode=:qr OR isbn=:qr LIMIT 1") suspend fun byQR(qr:String):Manga?
    @Insert suspend fun insert(m:Manga):Long
    @Update suspend fun update(m:Manga)
    @Delete suspend fun delete(m:Manga)
}
