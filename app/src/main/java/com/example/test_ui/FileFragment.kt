package com.example.test_ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Adapter
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class FileFragment: Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.file_fragment, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        init(view)
    }
    private fun init(view: View){
        val recycle = view.findViewById<RecyclerView>(R.id.rcv_item_file)
        val itemFile1 = ItemFile(1, "PDF",R.drawable.file_img, "23MB", FileType.PDF)
        val itemFile2 = ItemFile(2, "DOC", R.drawable.file_img, "65KB", FileType.DOC)
        val itemFile3 = ItemFile(3, "PDF",R.drawable.file_img, "23MB", FileType.PDF)
        val itemFile4 = ItemFile(4, "DOC", R.drawable.file_img, "65KB", FileType.DOC)
        val itemFile5 = ItemFile(5, "PDF",R.drawable.file_img, "23MB", FileType.PDF)
        val itemFile6 = ItemFile(6, "DOC", R.drawable.file_img, "65KB", FileType.DOC)
        val itemFile7 = ItemFile(7, "PDF",R.drawable.file_img, "23MB", FileType.PDF)
        val itemFile8 = ItemFile(8, "DOC", R.drawable.file_img, "65KB", FileType.DOC)
        val itemFile9 = ItemFile(9, "PDF",R.drawable.file_img, "23MB", FileType.PDF)
        val itemFile10 = ItemFile(10, "DOC", R.drawable.file_img, "65KB", FileType.DOC)
        val itemFile11 = ItemFile(11, "PDF",R.drawable.file_img, "23MB", FileType.PDF)
        val itemFile12 = ItemFile(12, "DOC", R.drawable.file_img, "65KB", FileType.DOC)
        val listFile = listOf(itemFile1, itemFile2, itemFile3, itemFile4, itemFile5, itemFile6, itemFile7, itemFile8, itemFile9, itemFile10, itemFile11, itemFile12)
        val adapterFile = AdapterFile(listFile)
        recycle?.adapter = adapterFile
        recycle?.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
    }
}