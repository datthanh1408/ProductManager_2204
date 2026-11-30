package com.example.productmanager_2204


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ProductAdapter(
    private val danhSach: MutableList<Product>,
    private val onDelete: (Int) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ViewHolder>() {

    // Ánh xạ các View trong item_product.xml
    class ViewHolder(view: View) :
        RecyclerView.ViewHolder(view) {

        val txtTenSP: TextView =
            view.findViewById(R.id.txtTenSP)

        val txtMaSP: TextView =
            view.findViewById(R.id.txtMaSP)

        val txtSoLuong: TextView =
            view.findViewById(R.id.txtSoLuong)
    }

    // Tạo giao diện một dòng
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)

        return ViewHolder(view)
    }

    // Gán dữ liệu vào từng dòng
    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val sp = danhSach[position]

        holder.txtTenSP.text = sp.tenSP_2204
        holder.txtMaSP.text = "Mã: ${sp.maSP_2204}"
        holder.txtSoLuong.text = "Số lượng: ${sp.soLuong_2204}"
        // Nhấn giữ một sản phẩm để yêu cầu xóa
        holder.itemView.setOnLongClickListener {

            val viTri = holder.bindingAdapterPosition

            if (viTri != RecyclerView.NO_POSITION) {
                onDelete(viTri)
            }

            true
        }
    }

    // Số phần tử của danh sách
    override fun getItemCount(): Int = danhSach.size
}
