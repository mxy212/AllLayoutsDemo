package com.example.alllayoutsdemo

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

class ConstraintLayout2Fragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // 加载布局文件 constraint_layout_2.xml
        return inflater.inflate(R.layout.constraint_layout_2, container, false)
    }

    companion object {
        @JvmStatic
        fun newInstance() = ConstraintLayout2Fragment()
    }
}