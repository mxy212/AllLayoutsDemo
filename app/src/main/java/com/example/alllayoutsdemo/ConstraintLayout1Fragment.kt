package com.example.alllayoutsdemo

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

class ConstraintLayout1Fragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // 加载布局文件 constraint_layout_1.xml
        return inflater.inflate(R.layout.constraint_layout_1, container, false)
    }

    companion object {
        // 工厂方法，用于创建 Fragment 实例
        @JvmStatic
        fun newInstance() = ConstraintLayout1Fragment()
    }
}