package com.example.productmanager_2204

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ProductFragment : Fragment(R.layout.fragment_product) {

    // Danh sách dữ liệu lưu trong RAM
    companion object {
        private val danhSach = mutableListOf(
            Product("SP01", "Bàn phím", 5),
            Product("SP02", "Chuột máy tính", 8),
            Product("SP03", "Tai nghe", 4)
        )
    }

    private lateinit var adapter: ProductAdapter

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        // Ánh xạ RecyclerView
        val rvProduct =
            view.findViewById<RecyclerView>(R.id.rvProduct)

        // Sắp xếp danh sách theo chiều dọc
        rvProduct.layoutManager =
            LinearLayoutManager(requireContext())

        // Kết nối dữ liệu với Adapter
        adapter = ProductAdapter(danhSach)

        // Gán Adapter cho RecyclerView
        rvProduct.adapter = adapter
    }
}
