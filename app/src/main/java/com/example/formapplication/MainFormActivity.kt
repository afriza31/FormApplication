package com.example.formapplication

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.formapplication.databinding.ActivityMainFormBinding

class MainFormActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainFormBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSubmit.setOnClickListener { submitForm() }
    }

    private fun submitForm() = with(binding) {
        val fullName = etFullName.text.toString().trim()
        val username = etUsername.text.toString().trim()
        val ageStr   = etAge.text.toString().trim()
        val email    = etEmail.text.toString().trim()
        val pass     = etPassword.text.toString()
        val confirm  = etConfirmPassword.text.toString()

        // === 1) SEMUA KOSONG (termasuk gender belum dipilih) ===
        if (fullName.isEmpty()
            && username.isEmpty()
            && ageStr.isEmpty()
            && email.isEmpty()
            && pass.isEmpty()
            && confirm.isEmpty()
            && !rbMale.isChecked && !rbFemale.isChecked
        ) {
            Toast.makeText(this@MainFormActivity, "Lengkapi semua form terlebih dahulu.", Toast.LENGTH_SHORT).show()
            return@with
        }

        // === 2) SATU-PER-SATU: tampilkan toast spesifik untuk kolom pertama yang kosong ===
        else if (fullName.isEmpty()) {
            Toast.makeText(this@MainFormActivity, "Nama tidak boleh kosong.", Toast.LENGTH_SHORT).show()
            etFullName.requestFocus(); return@with
        } else if (username.isEmpty()) {
            Toast.makeText(this@MainFormActivity, "Username tidak boleh kosong.", Toast.LENGTH_SHORT).show()
            etUsername.requestFocus(); return@with
        } else if (ageStr.isEmpty()) {
            Toast.makeText(this@MainFormActivity, "Umur tidak boleh kosong.", Toast.LENGTH_SHORT).show()
            etAge.requestFocus(); return@with
        } else if (email.isEmpty()) {
            Toast.makeText(this@MainFormActivity, "Email tidak boleh kosong.", Toast.LENGTH_SHORT).show()
            etEmail.requestFocus(); return@with
        } else if (pass.isEmpty()) {
            Toast.makeText(this@MainFormActivity, "Password tidak boleh kosong.", Toast.LENGTH_SHORT).show()
            etPassword.requestFocus(); return@with
        } else if (confirm.isEmpty()) {
            Toast.makeText(this@MainFormActivity, "Konfirmasi password tidak boleh kosong.", Toast.LENGTH_SHORT).show()
            etConfirmPassword.requestFocus(); return@with
        } else if (!rbMale.isChecked && !rbFemale.isChecked) {
            Toast.makeText(this@MainFormActivity, "Pilih gender terlebih dahulu.", Toast.LENGTH_SHORT).show()
            return@with
        }


        // --- Validasi umur ---
        val age = ageStr.toIntOrNull()
        if (age == null || age <= 0) {
            Toast.makeText(this@MainFormActivity, "Umur harus berupa angka yang valid.", Toast.LENGTH_SHORT).show()
            etAge.requestFocus(); return@with
        }

        // --- Validasi email ---
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this@MainFormActivity, "Format email tidak valid.", Toast.LENGTH_SHORT).show()
            etEmail.requestFocus(); return@with
        }

        // --- Password match ---
        if (pass != confirm) {
            Toast.makeText(this@MainFormActivity, "Password dan konfirmasi tidak sama.", Toast.LENGTH_SHORT).show()
            etConfirmPassword.requestFocus(); return@with
        }

        // --- Gender wajib dipilih (if/else) ---
        var gender = ""
        if (rbMale.isChecked) {
            gender = "Laki-laki"
        } else if (rbFemale.isChecked) {
            gender = "Perempuan"
        } else {
            Toast.makeText(this@MainFormActivity, "Pilih gender terlebih dahulu.", Toast.LENGTH_SHORT).show()
            return@with
        }

        // --- Kirim data ---
        val intent = Intent(this@MainFormActivity, ResultFormActivity::class.java)
            .putExtra(ResultFormActivity.KEY_FULLNAME, fullName)
            .putExtra(ResultFormActivity.KEY_USERNAME, username)
            .putExtra(ResultFormActivity.KEY_AGE, age)
            .putExtra(ResultFormActivity.KEY_EMAIL, email)
            .putExtra(ResultFormActivity.KEY_GENDER, gender)
        startActivity(intent)
    }

}
