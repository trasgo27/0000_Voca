package com.voca.wordclassifier.ui.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.voca.wordclassifier.databinding.ActivityMainBinding
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.storage.ktx.storage
import com.google.firebase.ktx.Firebase

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // --- CONNECT TO FIREBASE EMULATORS ---
        // 10.0.2.2 is the special IP for the Android Emulator to access your computer's localhost
        try {
            Firebase.auth.useEmulator("10.0.2.2", 9099)
            Firebase.firestore.useEmulator("10.0.2.2", 8080)
            Firebase.storage.useEmulator("10.0.2.2", 9199)
        } catch (e: Exception) {
            // This ensures we don't crash if the emulator setup is called twice
        }
    }
}
