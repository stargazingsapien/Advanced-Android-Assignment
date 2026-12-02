package com.example.q1

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import java.util.concurrent.Executors

data class CatalogItem(val id: Int, val title: String)

class CatalogAdapter : ListAdapter<CatalogItem, CatalogAdapter.ItemHolder>(DIFF) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_catalog, parent, false)
        return ItemHolder(view)
    }

    override fun onBindViewHolder(holder: ItemHolder, position: Int) = holder.bind(getItem(position))

    class ItemHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val title: TextView = view.findViewById(R.id.itemTitle)
        fun bind(item: CatalogItem) { title.text = item.title }
    }

    companion object {
        private val DIFF = object : DiffUtil.ItemCallback<CatalogItem>() {
            override fun areItemsTheSame(oldItem: CatalogItem, newItem: CatalogItem) = oldItem.id == newItem.id
            override fun areContentsTheSame(oldItem: CatalogItem, newItem: CatalogItem) = oldItem == newItem
        }
    }
}

class MainActivity : AppCompatActivity() {
    private val worker = Executors.newSingleThreadExecutor()
    private val mainHandler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val adapter = CatalogAdapter()
        findViewById<RecyclerView>(R.id.itemList).apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            setHasFixedSize(true)
            this.adapter = adapter
        }

        // Simulate parsing a large catalog off the UI thread; only submit the completed list on main.
        worker.execute {
            val items = (1..5_000).map { CatalogItem(it, "Catalog item $it") }
            mainHandler.post { if (!isFinishing && !isDestroyed) adapter.submitList(items) }
        }
    }

    override fun onDestroy() {
        worker.shutdownNow()
        super.onDestroy()
    }
}
