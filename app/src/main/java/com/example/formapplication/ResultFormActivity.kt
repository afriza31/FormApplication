package com.example.formapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.formapplication.databinding.ActivityResultFormBinding

class ResultFormActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultFormBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // === Ambil data dari Intent (sesuai format yang diminta) ===
        val fullName = intent.getStringExtra(KEY_FULLNAME).orEmpty()
        val username = intent.getStringExtra(KEY_USERNAME).orEmpty()
        val age      = intent.getIntExtra(KEY_AGE, 0)
        val email    = intent.getStringExtra(KEY_EMAIL).orEmpty()
        val gender   = intent.getStringExtra(KEY_GENDER).orEmpty()

        binding.tvResFullName.text = "Full Name: $fullName"
        binding.tvResUsername.text = "Username: $username"
        binding.tvResAge.text      = "Age: $age"
        binding.tvResEmail.text    = "Email: $email"
        binding.tvResGender.text   = "Gender: $gender"
    }

    companion object {
        const val KEY_FULLNAME = "key_fullname"
        const val KEY_USERNAME = "key_username"
        const val KEY_AGE      = "key_age"
        const val KEY_EMAIL    = "key_email"
        const val KEY_GENDER   = "key_gender"
    }
}
