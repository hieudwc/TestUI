package com.example.test_ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView

import androidx.recyclerview.widget.RecyclerView

class AdapterFile (val listFile:List<ItemFile>): RecyclerView.Adapter<AdapterFile.ViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
       val itemView = LayoutInflater.from(parent.context).inflate(R.layout.item_file, parent, false)
        return ViewHolder(itemView)
    }
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        val imgFile:ImageView = itemView.findViewById<ImageView>(R.id.img_file)
        val nameFile = itemView.findViewById<TextView>(R.id.txt_nameFile)
        val sizeFile = itemView.findViewById<TextView>(R.id.txt_size_file)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val itemFile = listFile[position]
        holder.imgFile.setImageResource(itemFile.img)
        holder.nameFile.text = itemFile.name
        holder.sizeFile.text = itemFile.size
    }

    override fun getItemCount(): Int {
        return listFile.size
    }

}