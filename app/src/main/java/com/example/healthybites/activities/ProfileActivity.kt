package com.example.healthybites.activities

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.util.Base64
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.healthybites.R
import com.example.healthybites.utils.AccountRules
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import java.io.ByteArrayOutputStream

class ProfileActivity : AppCompatActivity() {

    private var etName: EditText? = null
    private var etPhone: EditText? = null
    private var etPassword: EditText? = null
    private var imgProfile: ImageView? = null
    private var btnSave: Button? = null

    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    // Variable to hold the converted image string
    private var encodedImageString: String? = null

    // Image Picker Launcher
    private val pickImageLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            // 1. Show preview immediately using Glide
            imgProfile?.let {
                Glide.with(this)
                    .load(uri)
                    .circleCrop()
                    .into(it)
            }
            // 2. Convert to Base64 String immediately
            encodedImageString = processImage(uri)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        etName = findViewById(R.id.etProfileName)
        etPhone = findViewById(R.id.etProfilePhone)
        etPassword = findViewById(R.id.etProfilePassword)
        imgProfile = findViewById(R.id.imgProfile)
        btnSave = findViewById(R.id.btnSaveProfile)

        loadUserData()

        // Click Image -> Open Gallery
        imgProfile?.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        // Click Save
        btnSave?.setOnClickListener {
            updateProfile()
        }
    }

    private fun loadUserData() {
        val userId = auth.currentUser?.uid ?: return

        db.collection("users").document(userId).get()
            .addOnSuccessListener { document ->
                if (document.exists()) {
                    etName?.setText(document.getString("name"))
                    etPhone?.setText(document.getString("phone"))

                    // Load existing profile image (Base64 String)
                    val base64Image = document.getString("profileImage")
                    if (base64Image != null && base64Image.isNotEmpty()) {
                        try {
                            // Convert Text back to Image
                            val decodedBytes = Base64.decode(base64Image, Base64.DEFAULT)
                            val decodedBitmap = BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.size)
                            imgProfile?.setImageBitmap(decodedBitmap)
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    }
                }
            }
    }

    // HELPER: Compresses image and converts to String
    private fun processImage(imageUri: Uri): String? {
        try {
            // 1. Get Bitmap from URI
            val bitmap = MediaStore.Images.Media.getBitmap(contentResolver, imageUri)

            // 2. Resize Bitmap (Max 500x500 to save space)
            val scaledBitmap = Bitmap.createScaledBitmap(bitmap, 500, 500, true)

            // 3. Compress to JPEG
            val byteArrayOutputStream = ByteArrayOutputStream()
            scaledBitmap.compress(Bitmap.CompressFormat.JPEG, 60, byteArrayOutputStream) // 60% quality
            val byteArray = byteArrayOutputStream.toByteArray()

            // 4. Convert to String
            return Base64.encodeToString(byteArray, Base64.DEFAULT)

        } catch (e: Exception) {
            Toast.makeText(this, "Failed to process image", Toast.LENGTH_SHORT).show()
            return null
        }
    }

    private fun updateProfile() {
        val userId = auth.currentUser?.uid ?: return
        val newName = etName?.text.toString()
        val newPhone = etPhone?.text.toString()
        val newPassword = AccountRules.cleanPassword(etPassword?.text.toString())

        val userMap = HashMap<String, Any>()
        userMap["name"] = newName
        userMap["phone"] = newPhone

        // Only update image if changed
        if (encodedImageString != null) {
            userMap["profileImage"] = encodedImageString!!
        }

        // Update Firestore
        db.collection("users").document(userId).update(userMap)
            .addOnSuccessListener {
                Toast.makeText(this, "Profile Updated!", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener {
                Toast.makeText(this, "Error updating profile", Toast.LENGTH_SHORT).show()
            }

        // Update Password
        if (newPassword.isNotEmpty()) {
            val error = AccountRules.passwordError(newPassword)
            if (error == null) {
                auth.currentUser?.updatePassword(newPassword)
            } else {
                Toast.makeText(this, error, Toast.LENGTH_SHORT).show()
            }
        }
    }
}