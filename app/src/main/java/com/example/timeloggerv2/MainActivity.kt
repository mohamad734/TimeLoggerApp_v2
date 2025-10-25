package com.example.timeloggerv2

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.*
import android.widget.Button

class MainActivity : AppCompatActivity() {
    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        db = AppDatabase.getInstance(applicationContext)

        val btnRecord = findViewById<Button>(R.id.btnRecord)
        val btnView = findViewById<Button>(R.id.btnView)

        btnRecord.setOnClickListener {
            val now = Date().time
            lifecycleScope.launch(Dispatchers.IO) {
                db.recordDao().insert(Record(0, now))
                launch(Dispatchers.Main) {
                    Snackbar.make(btnRecord, "تم تسجيل الوقت", Snackbar.LENGTH_SHORT).show()
                }
            }
        }

        btnView.setOnClickListener {
            startActivity(Intent(this, RecordsActivity::class.java))
        }
    }
}
