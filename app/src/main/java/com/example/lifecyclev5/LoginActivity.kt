package com.example.lifecyclev5


import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.lifecycle.lifecycleScope
import com.example.lifecyclev5.data.UserPrefs
import com.example.lifecyclev5.databinding.ActivityLoginBinding
import kotlinx.coroutines.launch


class LoginActivity : ComponentActivity() {
    private lateinit var binding: ActivityLoginBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)



        lifecycleScope.launch {
            val loggedIn = UserPrefs.isLoggedIn(this@LoginActivity)
            if (loggedIn) {
                goToProfile()
            }
        }


        binding.btnLogin.setOnClickListener {
            val user = binding.etUsername.text?.toString()?.trim().orEmpty()
            val pass = binding.etPassword.text?.toString()?.trim().orEmpty()



            if (user == "student" && pass == "1234") {
                lifecycleScope.launch {
                    UserPrefs.setLoggedIn(this@LoginActivity, true)
                    UserPrefs.setUsername(this@LoginActivity, user)
                    Toast.makeText(this@LoginActivity, "Inloggad!", Toast.LENGTH_SHORT).show()
                    goToProfile()
                }
            } else {
                Toast.makeText(this, "Fel användarnamn eller lösenord", Toast.LENGTH_SHORT).show()
            }
        }
    }


    private fun goToProfile() {
        startActivity(Intent(this, ProfileActivity::class.java))
        finish()
    }
}