package za.ac.iie.languagechangeinputandoutput

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.EditText
import android.widget.Switch

import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)




// get the button using the id we set on the user interface
            val clickMeButton = findViewById<Button>(R.id.btnClickMe)

        //get the text view and edit
            val welcomeTextView = findViewById<TextView>(R.id.txtWelcome)
            val nameEditText = findViewById<EditText>(R.id.txfName)
        //zulu switch
        val zuluSwitch = findViewById<Switch>(R.id.zuluSwitch)

        //add code to the button that happens when it is clicked
            clickMeButton.setOnClickListener {
                var greeting: String

                if (zuluSwitch.isChecked) {
                    greeting = "Sawubona, ${nameEditText.text}!"
                } else {
                    greeting = "Greetings, ${nameEditText.text}!"
                }

                welcomeTextView.text = greeting
                //without zulu
              //  welcomeTextView.text = "Welcome, ${nameEditText.text}!"



            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }
    }
}