package com.example.timeloggerv2

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.*

class RecordsActivity : AppCompatActivity(), RecordsAdapter.Listener {

    private lateinit var db: AppDatabase
    private lateinit var adapter: RecordsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_records)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "السجل"

        db = AppDatabase.getInstance(applicationContext)
        val rv = findViewById<RecyclerView>(R.id.rvRecords)
        rv.layoutManager = LinearLayoutManager(this)
        adapter = RecordsAdapter(this)
        rv.adapter = adapter

        loadRecords()
    }

    private fun loadRecords() {
        lifecycleScope.launch(Dispatchers.IO) {
            val list = db.recordDao().getAllDesc()
            withContext(Dispatchers.Main) { adapter.submitList(list) }
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            finish(); return true
        }
        return super.onOptionsItemSelected(item)
    }

    override fun onDelete(record: Record) {
        AlertDialog.Builder(this)
            .setTitle("تأكيد الحذف")
            .setMessage("هل تريد حذف هذا السجل؟")
            .setPositiveButton("نعم") { _, _ ->
                lifecycleScope.launch(Dispatchers.IO) {
                    db.recordDao().delete(record)
                    loadRecords()
                }
            }
            .setNegativeButton("إلغاء", null)
            .show()
    }

    override fun onEdit(record: Record) {
        // show DatePicker then TimePicker to choose new date & time
        val calendar = Calendar.getInstance().apply { timeInMillis = record.timestamp }
        DatePickerDialog(this, { _, y, m, d ->
            calendar.set(Calendar.YEAR, y); calendar.set(Calendar.MONTH, m); calendar.set(Calendar.DAY_OF_MONTH, d)
            TimePickerDialog(this, { _, hour, minute ->
                calendar.set(Calendar.HOUR_OF_DAY, hour); calendar.set(Calendar.MINUTE, minute); calendar.set(Calendar.SECOND, 0)
                val newTs = calendar.timeInMillis
                lifecycleScope.launch(Dispatchers.IO) {
                    db.recordDao().update(record.copy(timestamp = newTs))
                    loadRecords()
                }
            }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true).show()
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show()
    }
}
