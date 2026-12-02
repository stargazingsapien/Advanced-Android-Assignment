package com.example.q4

import android.os.Bundle
import android.util.TypedValue
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.divider.MaterialDivider

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val root = findViewById<View>(R.id.main)
        val initialPadding = intArrayOf(root.paddingLeft, root.paddingTop, root.paddingRight, root.paddingBottom)
        ViewCompat.setOnApplyWindowInsetsListener(root) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(initialPadding[0] + bars.left, initialPadding[1] + bars.top,
                initialPadding[2] + bars.right, initialPadding[3] + bars.bottom)
            insets
        }

        val list = findViewById<LinearLayout>(R.id.catalogItems)
        val entries = listOf("Notebook", "Pencil", "Water bottle", "Backpack", "Desk lamp", "Headphones")
        val rowHeight = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 56f, resources.displayMetrics).toInt()
        entries.forEachIndexed { index, name ->
            val row = TextView(this).apply {
                text = "${index + 1}. $name"
                textSize = 18f
                gravity = Gravity.CENTER_VERTICAL
                minHeight = rowHeight
                setPadding(8, 0, 8, 0)
                contentDescription = "Catalog item ${index + 1}: $name"
            }
            list.addView(row, ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
            if (index < entries.lastIndex) list.addView(MaterialDivider(this))
        }
    }
}
