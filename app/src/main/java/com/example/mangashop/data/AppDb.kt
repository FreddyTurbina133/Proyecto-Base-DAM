
package com.example.mangashop.data
import android.content.Context
import androidx.room.*
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.*
@Database(entities=[User::class,Manga::class], version=1)
abstract class AppDb: RoomDatabase(){
    abstract fun userDao():UserDao; abstract fun mangaDao():MangaDao
    companion object{
        @Volatile private var I:AppDb?=null
        fun get(ctx:Context)= I?: synchronized(this){
            Room.databaseBuilder(ctx.applicationContext, AppDb::class.java,"manga.db")
                .addCallback(object:Callback(){
                    override fun onCreate(db:SupportSQLiteDatabase){ super.onCreate(db)
                        CoroutineScope(Dispatchers.IO).launch{
                            val u = get(ctx).userDao(); val m = get(ctx).mangaDao()
                            u.insert(User(email="admin@local", password="admin123", role="ADMIN"))
                            u.insert(User(email="user@local", password="user1234", role="USER"))
                            m.insert(Manga(titulo="One Piece 1", autor="Eiichiro Oda", isbn="9781234567890", qrCode="manga:1", stock=12, precio=7990))
                            m.insert(Manga(titulo="Naruto 1", autor="Masashi Kishimoto", isbn="9789876543210", qrCode="manga:2", stock=8, precio=6990))
                        }
                    }
                }).build().also{ I=it }
        }
    }
}
