package com.example.myapplication
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R // Make sure this import is correct

class ViewNamesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_names)

        val namesTextView = findViewById<TextView>(R.id.names_text_view)

        // 1. Get the list of names from the Intent that started this activity
        val namesList = intent.getStringArrayListExtra("NAMES_LIST")

        // 2. Check if the list is valid
        if (namesList != null && namesList.isNotEmpty()) {
            // 3. Display the names
            // The .joinToString("\n") function puts each name on a new line.
            namesTextView.text = namesList.joinToString("\n")
        } else {
            // 4. Show a message if no names were sent
            namesTextView.text = "No names found."
        }
    }
}
    