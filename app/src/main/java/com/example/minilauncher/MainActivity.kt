package com.example.minilauncher

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pm = packageManager
        val q = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
        val apps = pm.queryIntentActivities(q, 0)
            .sortedBy { it.loadLabel(pm).toString().lowercase() }

        val grid = GridView(this)
        grid.numColumns = 4
        grid.adapter = object : BaseAdapter() {
            override fun getCount() = apps.size
            override fun getItem(p: Int) = apps[p]
            override fun getItemId(p: Int) = p.toLong()
            override fun getView(p: Int, v: View?, parent: ViewGroup): View {
                val a = apps[p]
                val row = LinearLayout(this@MainActivity)
                row.orientation = LinearLayout.VERTICAL
                row.gravity = Gravity.CENTER
                row.setPadding(8, 24, 8, 24)
                val icon = ImageView(this@MainActivity)
                icon.setImageDrawable(a.loadIcon(pm))
                icon.layoutParams = LinearLayout.LayoutParams(120, 120)
                val label = TextView(this@MainActivity)
                label.text = a.loadLabel(pm)
                label.textSize = 12f
                label.maxLines = 1
                label.gravity = Gravity.CENTER
                label.setTextColor(Color.WHITE)
                row.addView(icon)
                row.addView(label)
                return row
            }
        }
        grid.setOnItemClickListener { _, _, i, _ ->
            pm.getLaunchIntentForPackage(apps[i].activityInfo.packageName)
                ?.let { startActivity(it) }
        }
        setContentView(grid)
    }
}
