package com.example.application_monile

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    companion object {
        private const val TAG = "TP02"
        private const val KEY_MESSAGE = "result_message"
    }

    private lateinit var resultTextView: TextView
    private lateinit var showMessageButton: Button
    private lateinit var showInfoButton: Button
    private lateinit var clearButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        resultTextView = findViewById(R.id.resultTextView)
        showMessageButton = findViewById(R.id.showMessageButton)
        showInfoButton = findViewById(R.id.showInfoButton)
        clearButton = findViewById(R.id.clearButton)

        if (savedInstanceState != null) {
            resultTextView.text = savedInstanceState.getString(KEY_MESSAGE, "Aucun message affiché pour le moment.")
        }

        showMessageButton.setOnClickListener {
            onShowMessageClicked()
        }

        showInfoButton.setOnClickListener {
            onShowInfoClicked()
        }

        clearButton.setOnClickListener {
            onClearClicked()
        }

        Log.d(TAG, "onCreate appelé")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(KEY_MESSAGE, resultTextView.text.toString())
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart appelé")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume appelé")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause appelé")
    }

    private fun onShowMessageClicked() {
        resultTextView.text = "Bravo, le premier bouton fonctionne !"
        Toast.makeText(this, "Action effectuée", Toast.LENGTH_SHORT).show()
        Log.d(TAG, "Bouton Afficher un message cliqué")
    }

    private fun onShowInfoClicked() {
        resultTextView.text = "Application : TP03\nDéveloppeur : Ryan\nLangage : Kotlin\nVersion : 1.0"
        Toast.makeText(this, "Informations affichées", Toast.LENGTH_SHORT).show()
        Log.d(TAG, "Bouton Afficher les informations cliqué")
    }

    private fun onClearClicked() {
        resultTextView.text = "Aucun message affiché pour le moment."
        Toast.makeText(this, "Affichage réinitialisé", Toast.LENGTH_SHORT).show()
        Log.d(TAG, "Bouton Réinitialiser cliqué")
    }
}