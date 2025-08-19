package com.example.test_ui

class ItemFile (
val id : Int,
    val name:String,
val img:Int,
val size:String,
    val type:FileType,
) {
}
enum class FileType{
    DOC, PDF
}