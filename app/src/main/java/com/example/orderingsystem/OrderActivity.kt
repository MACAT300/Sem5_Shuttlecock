package com.example.orderingsystem

import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.orderingsystem.adapter.OrderAdapter
import com.example.orderingsystem.data.CartManager

class OrderActivity : AppCompatActivity() {

    // 显示总价格的 TextView
    private lateinit var totalText: TextView
    private lateinit var recycler: RecyclerView
    private lateinit var emptyText: TextView
    private lateinit var bottomBar: LinearLayout
    private lateinit var emptyState: LinearLayout


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.order_page)

        emptyText = findViewById(R.id.emptyText)
        bottomBar = findViewById(R.id.bottomBar)
        emptyState = findViewById(R.id.emptyState)

        // 获取 RecyclerView 和 Total Price TextView
        recycler = findViewById(R.id.orderRecyclerView)
        totalText = findViewById(R.id.totalPrice)

        // 设置 RecyclerView 为垂直列表
        recycler.layoutManager = LinearLayoutManager(this)

        // 创建 Adapter，并传入更新总价的 callback
        val adapter = OrderAdapter(CartManager.cartList) {
            updateTotal()
        }

        // 将 Adapter 绑定到 RecyclerView
        recycler.adapter = adapter

        // 页面打开时先计算一次总价格
        updateTotal()

        // 返回按钮
        findViewById<ImageButton>(R.id.backButton).setOnClickListener {
            finish() // 关闭当前页面
        }

        // Confirm Order 按钮
        findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.confirmButton)
            .setOnClickListener {
                showLoginDialog()
            }
    }

    /**
     * 显示登录弹窗
     */
    private fun showLoginDialog() {

        // 加载自定义 Login Dialog Layout
        val dialogView = layoutInflater.inflate(
            R.layout.dialog_login,
            null
        )

        // 创建 AlertDialog
        val dialog = AlertDialog.Builder(this)
            .setView(dialogView)
            .setCancelable(false) // 不允许点击外部关闭
            .create()

        // Login 按钮
        dialogView.findViewById<androidx.appcompat.widget.AppCompatButton>(
            R.id.btnLoginSubmit
        ).setOnClickListener {

            // 登录成功后显示照片弹窗
            showPhotoDialog()

            // 关闭 Login Dialog
            dialog.dismiss()
        }

        // 点击右上角叉叉关闭弹窗
        dialogView.findViewById<ImageButton>(
            R.id.btnCloseLogin
        ).setOnClickListener {

            dialog.dismiss()
        }

        // 显示 Dialog
        dialog.show()
    }

    /**
     * 显示付款二维码 / 照片弹窗
     */
    private fun showPhotoDialog() {

        // 加载自定义 Photo Dialog Layout
        val dialogView = layoutInflater.inflate(
            R.layout.dialog_photo,
            null
        )

        // 创建 Dialog
        val dialog = AlertDialog.Builder(this)
            .setView(dialogView)
            .setCancelable(false)
            .create()

        // 点击右上角叉叉关闭弹窗
        dialogView.findViewById<ImageButton>(
            R.id.btnClosePhoto
        ).setOnClickListener {

            dialog.dismiss()
        }

        // 显示 Dialog
        dialog.show()
    }

    /**
     * 重新计算购物车总价格
     */


    private fun updateTotal() {

        // 商品价格 × 数量
        val total = CartManager.cartList.sumOf {
            it.product.price * it.quantity
        }

        // 显示总价格
        totalText.text = "Total: RM %.2f".format(total)

        // 判断购物车是否为空
        val isEmpty = CartManager.cartList.isEmpty()

        emptyState.visibility = if (isEmpty) View.VISIBLE else View.GONE
        recycler.visibility = if (isEmpty) View.GONE else View.VISIBLE
        bottomBar.visibility = if (isEmpty) View.GONE else View.VISIBLE
        bottomBar.visibility = if (isEmpty) View.GONE else View.VISIBLE
    }
}