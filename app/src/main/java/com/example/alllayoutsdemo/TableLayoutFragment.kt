package com.example.alllayoutsdemo

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

// 移除重复的类定义，只保留一个 TableLayoutFragment
class TableLayoutFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // 修正布局引用：加载之前创建的 table_layout.xml（而非 fragment_table_layout）
        return inflater.inflate(R.layout.table_layout, container, false)
    }

    companion object {
        /**
         * 工厂方法，用于创建 fragment 实例（如需传递参数可使用）
         */
        @JvmStatic
        fun newInstance() = TableLayoutFragment()
    }
}