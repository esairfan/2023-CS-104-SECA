package com.example.evaluation

import android.app.DatePickerDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import java.util.*

class EventRegistrationActivity : AppCompatActivity() {

    private lateinit var etFullName: EditText
    private lateinit var etPhone: EditText
    private lateinit var etEmail: EditText
    private lateinit var spinnerEventType: Spinner
    private lateinit var tvSelectedDate: TextView
    private lateinit var rgGender: RadioGroup
    private lateinit var cbTerms: CheckBox
    private lateinit var ivProfile: ImageView
    private var selectedDate: String = ""
    private var imageUri: Uri? = null

    private val pickImage = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            imageUri = it
            ivProfile.setImageURI(it)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_event_registration)

        etFullName = findViewById(R.id.etFullName)
        etPhone = findViewById(R.id.etPhone)
        etEmail = findViewById(R.id.etEmail)
        spinnerEventType = findViewById(R.id.spinnerEventType)
        tvSelectedDate = findViewById(R.id.tvSelectedDate)
        rgGender = findViewById(R.id.rgGender)
        cbTerms = findViewById(R.id.cbTerms)
        ivProfile = findViewById(R.id.ivProfile)

        findViewById<Button>(R.id.btnSelectDate).setOnClickListener {
            showDatePicker()
        }

        findViewById<Button>(R.id.btnUploadImage).setOnClickListener {
            pickImage.launch("image/*")
        }

        findViewById<Button>(R.id.btnSubmit).setOnClickListener {
            validateAndSubmit()
        }
    }

    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(this, { _, yearSelected, monthOfYear, dayOfMonth ->
            selectedDate = "$dayOfMonth/${monthOfYear + 1}/$yearSelected"
            tvSelectedDate.text = "Selected Date: $selectedDate"
        }, year, month, day)
        datePickerDialog.show()
    }

    private fun validateAndSubmit() {
        val fullName = etFullName.text.toString().trim()
        val phone = etPhone.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val eventType = spinnerEventType.selectedItem.toString()
        val genderId = rgGender.checkedRadioButtonId

        if (fullName.isEmpty()) {
            etFullName.error = "Full Name is required"
            etFullName.requestFocus()
            return
        }
        if (phone.isEmpty()) {
            etPhone.error = "Phone number is required"
            etPhone.requestFocus()
            return
        }
        if (email.isEmpty() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.error = "Enter a valid email address"
            etEmail.requestFocus()
            return
        }
        if (selectedDate.isEmpty()) {
            Toast.makeText(this, "Please select an event date", Toast.LENGTH_SHORT).show()
            return
        }
        if (genderId == -1) {
            Toast.makeText(this, "Please select gender", Toast.LENGTH_SHORT).show()
            return
        }
        if (!cbTerms.isChecked) {
            Toast.makeText(this, "You must accept the terms and conditions", Toast.LENGTH_SHORT).show()
            return
        }

        val gender = findViewById<RadioButton>(genderId).text.toString()

        AlertDialog.Builder(this)
            .setTitle("Confirm Registration")
            .setMessage("Do you want to submit your details?")
            .setPositiveButton("Confirm") { _, _ ->
                val intent = Intent(this, ConfirmationActivity::class.java).apply {
                    putExtra("FULL_NAME", fullName)
                    putExtra("PHONE", phone)
                    putExtra("EMAIL", email)
                    putExtra("EVENT_TYPE", eventType)
                    putExtra("EVENT_DATE", selectedDate)
                    putExtra("GENDER", gender)
                    imageUri?.let { putExtra("IMAGE_URI", it.toString()) }
                }
                startActivity(intent)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}