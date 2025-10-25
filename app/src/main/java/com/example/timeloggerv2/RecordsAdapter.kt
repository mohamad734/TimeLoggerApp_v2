package com.example.timeloggerv2

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.*

class RecordsAdapter(private val listener: Listener) : ListAdapter<Record, RecordsAdapter.VH>(Diff) {

    interface Listener { fun onDelete(record: Record); fun onEdit(record: Record) }

    companion object Diff : DiffUtil.ItemCallback<Record>() {
        override fun areItemsTheSame(oldItem: Record, newItem: Record) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Record, newItem: Record) = oldItem == newItem
    }

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val tvTimestamp: TextView = view.findViewById(R.id.tvTimestamp)
        val btnEdit: ImageButton = view.findViewById(R.id.btnEdit)
        val btnDelete: ImageButton = view.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_record_v2, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = getItem(position)
        val fmt = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault())
        holder.tvTimestamp.text = fmt.format(Date(item.timestamp))
        holder.btnDelete.setOnClickListener { listener.onDelete(item) }
        holder.btnEdit.setOnClickListener { listener.onEdit(item) }
        holder.itemView.setOnClickListener { listener.onEdit(item) }
    }
}
