
package com.example.mangashop.data
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity data class User(@PrimaryKey(autoGenerate = true) val id:Int=0, val email:String, val password:String, val role:String)
@Entity data class Manga(@PrimaryKey(autoGenerate = true) val id:Int=0, val titulo:String, val autor:String, val isbn:String?=null, val qrCode:String?=null, val stock:Int=0, val precio:Int=0, val imagenPath:String?=null)
