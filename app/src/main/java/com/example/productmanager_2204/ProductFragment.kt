package com.example.productmanager_2204

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import android.widget.TextView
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
        thongKe_2204()
        view.findViewById<Button>(R.id.btnThem)
            .setOnClickListener {
                themSanPham_2204()
            }

    }

    private fun themSanPham_2204() {

        // Lấy giao diện XML của Dialog
        val dialogView = layoutInflater.inflate(
            R.layout.dialog_add_product, null
        )

        // Ánh xạ các ô nhập
        val edtMa =
            dialogView.findViewById<EditText>(R.id.edtMaSP)

        val edtTen =
            dialogView.findViewById<EditText>(R.id.edtTenSP)

        val edtSL =
            dialogView.findViewById<EditText>(R.id.edtSoLuong)

        // Tạo Dialog
        val dialog = AlertDialog.Builder(requireContext())
            .setTitle("Thêm sản phẩm")
            .setView(dialogView)
            .setPositiveButton("Thêm", null)
            .setNegativeButton("Hủy", null)
            .create()

        dialog.show()

        dialog.getButton(AlertDialog.BUTTON_POSITIVE)
            .setOnClickListener {

                // Đọc dữ liệu người dùng nhập
                val ma = edtMa.text.toString().trim()
                val ten = edtTen.text.toString().trim()

                // Chuyển sang số nguyên an toàn
                val sl = edtSL.text.toString()
                    .trim().toIntOrNull()

                if (sl == null) {
                    edtSL.error = "Nhập số nguyên"
                    return@setOnClickListener
                }

                // Tạo đối tượng và thêm vào RAM
                danhSach.add(Product(ma, ten, sl))

                // Cập nhật RecyclerView
                adapter.notifyItemInserted(danhSach.lastIndex)
                thongKe_2204()

                dialog.dismiss()
            }
    }
    private fun thongKe_2204() {

        // Đếm số sản phẩm
        val soSP = danhSach.size

        // Tính tổng số lượng
        val tongSL = danhSach.sumOf { it.soLuong_2204 }

        view?.findViewById<TextView>(R.id.txtThongKe)
            ?.text = "$soSP sản phẩm | Tổng SL: $tongSL"
    }

}
