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
        adapter = ProductAdapter(danhSach) { viTri ->
            xoaSanPham_2204(viTri)
        }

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

                val ma = edtMa.text.toString().trim()
                val ten = edtTen.text.toString().trim()
                val sl = edtSL.text.toString()
                    .trim().toIntOrNull()

                // Xóa thông báo lỗi cũ
                edtMa.error = null
                edtTen.error = null
                edtSL.error = null

                // Kiểm tra mã rỗng
                if (ma.isEmpty()) {
                    edtMa.error = "Không được bỏ trống"
                    return@setOnClickListener
                }

                // Kiểm tra trùng mã
                if (danhSach.any {
                        it.maSP_2204.equals(ma, ignoreCase = true)
                    }) {
                    edtMa.error = "Mã sản phẩm đã tồn tại"
                    return@setOnClickListener
                }

                // Kiểm tra độ dài tên
                if (ten.length !in 2..40) {
                    edtTen.error = "Tên phải từ 2 đến 40 ký tự"
                    return@setOnClickListener
                }

                // Kiểm tra số lượng
                if (sl == null || sl !in 1..99) {
                    edtSL.error = "Số lượng phải từ 1 đến 99"
                    return@setOnClickListener
                }

                // Thêm nếu dữ liệu hợp lệ
                danhSach.add(Product(ma, ten, sl))

                // Cập nhật giao diện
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

    private fun xoaSanPham_2204(viTri: Int) {

        // Kiểm tra vị trí hợp lệ
        if (viTri !in danhSach.indices) return

        // Lấy sản phẩm được chọn
        val sp = danhSach[viTri]

        // Hiển thị Dialog xác nhận
        AlertDialog.Builder(requireContext())
            .setTitle("Xác nhận xóa")
            .setMessage("Bạn có muốn xóa ${sp.tenSP_2204} không?")

            .setPositiveButton("Xóa") { _, _ ->

                // Tìm đúng đối tượng cần xóa
                val index = danhSach.indexOfFirst { it === sp }

                if (index >= 0) {

                    // Xóa khỏi dữ liệu RAM
                    danhSach.removeAt(index)

                    // Cập nhật RecyclerView
                    adapter.notifyItemRemoved(index)

                    // Cập nhật thống kê
                    thongKe_2204()
                }
            }

            .setNegativeButton("Hủy", null)
            .show()
    }


}
