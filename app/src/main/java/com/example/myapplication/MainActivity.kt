// In: C:/Users/DELL/StudioProjects/MyApplication3/app/src/main/java/com/example/myapplication/MainActivity.kt

package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.myapplication.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var appDb: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        appDb = AppDatabase.getDatabase(this)

        binding.submitButton.setOnClickListener {
            val name = binding.nameEditText.text.toString().trim()
            if (name.isNotEmpty()) {
                lifecycleScope.launch {
                    appDb.nameDao().insert(Name(name = name))
                    binding.nameEditText.text.clear()
                    Toast.makeText(this@MainActivity, "Name saved!", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this@MainActivity, "Please enter a name.", Toast.LENGTH_SHORT).show()
            }
        }

        // --- FIX STARTS HERE ---
        binding.viewNamesButton.setOnClickListener {
            // 1. Create a simple Intent to start ListActivity.
            val intent = Intent(this@MainActivity, ListActivity::class.java)

            // 2. Start the activity. That's it!
            startActivity(intent)
        }
        // --- FIX ENDS HERE ---
    }
}
