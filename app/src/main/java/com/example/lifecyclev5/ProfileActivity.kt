package com.example.lifecyclev5


import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.lifecyclev5.data.Profile
import com.example.lifecyclev5.data.UserPrefs
import com.example.lifecyclev5.databinding.ActivityProfileBinding
import kotlinx.coroutines.launch


class ProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProfileBinding


    private val educations = listOf("Gymnasie", "YH", "Högskola", "Master", "Annat")


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.btnMenuProfile.setOnClickListener {
            Toast.makeText(this, "Redan på Profil", Toast.LENGTH_SHORT).show()
        }

        binding.btnMenuLogout.setOnClickListener {
            lifecycleScope.launch {
                UserPrefs.setLoggedIn(this@ProfileActivity, false)
                finish()
            }
        }



        binding.spEducation.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            educations
        )



        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                UserPrefs.profileFlow(this@ProfileActivity).collect { p ->
                    applyProfileToViews(p)
                }
            }
        }

        binding.btnSave.setOnClickListener {
            val age = binding.etAge.text?.toString()?.toIntOrNull() ?: 0
            val license = binding.cbLicense.isChecked
            val gender = when (binding.rgGender.checkedRadioButtonId) {
                binding.rbMale.id -> "Man"
                binding.rbFemale.id -> "Kvinna"
                binding.rbOther.id -> "Annan"
                else -> ""
            }
            val email = binding.etEmail.text?.toString()?.trim().orEmpty()
            val education = educations[binding.spEducation.selectedItemPosition]


            val profile = Profile(age, license, gender, email, education)


            lifecycleScope.launch {
                UserPrefs.saveProfile(this@ProfileActivity, profile)
                Toast.makeText(this@ProfileActivity, "Profil sparad", Toast.LENGTH_SHORT).show()
                showSavedSummary(profile)
            }
        }
    }

    private fun applyProfileToViews(p: Profile) {
        if (p.age > 0) binding.etAge.setText(p.age.toString()) else binding.etAge.setText("")
        binding.cbLicense.isChecked = p.hasDrivingLicense
        when (p.gender) {
            "Man" -> binding.rgGender.check(binding.rbMale.id)
            "Kvinna" -> binding.rgGender.check(binding.rbFemale.id)
            "Annan" -> binding.rgGender.check(binding.rbOther.id)
            else -> binding.rgGender.clearCheck()
        }
        binding.etEmail.setText(p.email)
        val idx = educations.indexOf(p.education).let { if (it >= 0) it else 0 }
        binding.spEducation.setSelection(idx)
        showSavedSummary(p)
    }

    private fun showSavedSummary(p: Profile) {
        val summary = if (p.isEmpty()) {
            "Ingen sparad data ännu"
        } else {
            """
Sparad profil:
• Ålder: ${'$'}{p.age}
• Körkort: ${'$'}{if (p.hasDrivingLicense) "Ja" else "Nej"}
• Kön: ${'$'}{p.gender}
• E‑post: ${'$'}{p.email}
• Utbildning: ${'$'}{p.education}
""".trimIndent()
        }
        binding.tvSaved.text = summary
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }


    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_profile -> true
            R.id.menu_logout -> {
                lifecycleScope.launch {
                    UserPrefs.setLoggedIn(this@ProfileActivity, false)
                    finish()
                }
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}