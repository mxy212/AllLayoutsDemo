package com.example.alllayoutsdemo

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.viewpager2.widget.ViewPager2  // 确保导入这个类
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 加载 activity_main.xml 布局
        setContentView(R.layout.activity_main)

        // 关键：通过 ID 获取 ViewPager2 实例，变量名必须是 viewPager
        val viewPager = findViewById<ViewPager2>(R.id.viewPager)
        // 获取 TabLayout 实例
        val tabLayout = findViewById<TabLayout>(R.id.tabLayout)

        // 初始化适配器
        val adapter = ViewPagerAdapter(this)

        // 添加所有 Fragment（确保每个 Fragment 都有 newInstance() 方法）
        adapter.addFragment(LinearLayoutFragment.newInstance(), "线性布局")
        adapter.addFragment(TableLayoutFragment.newInstance(), "表格布局")
        adapter.addFragment(ConstraintLayout1Fragment.newInstance(), "ConstraintLayoutTest")

        // 给 ViewPager 设置适配器
        viewPager.adapter = adapter

        // 关联 TabLayout 和 ViewPager
        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = adapter.getTitle(position)


        }
        // 添加所有 Fragment（包含本次的 constraint_layout_2）
        adapter.addFragment(LinearLayoutFragment.newInstance(), "线性布局")
        adapter.addFragment(TableLayoutFragment.newInstance(), "表格布局")
        adapter.addFragment(ConstraintLayout1Fragment.newInstance(), "计算器布局")
        adapter.addFragment(ConstraintLayout2Fragment.newInstance(), "太空飞行")  // 关联新 Fragment

        viewPager.adapter = adapter

        // 关联 TabLayout 和 ViewPager2
        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            when (position) {
                0 -> {
                    tab.setIcon(R.drawable.ic_satellite)
                    tab.text = "Space Stations"
                }
                1 -> {
                    tab.setIcon(R.drawable.ic_rocket)
                    tab.text = "Flights"
                }
                2 -> {
                    tab.setIcon(R.drawable.ic_rover)
                    tab.text = "Rovers"
                }
                3 -> tab.text = "太空飞行"  // 本次实验的 Tab
            }
        }.attach()
    }
}