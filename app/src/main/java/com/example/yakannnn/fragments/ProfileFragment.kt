package com.example.yakannnn.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.yakannnn.R
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class ProfileFragment : Fragment() {

    private lateinit var auth: FirebaseAuth
    private lateinit var firestore: FirebaseFirestore

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_profile, container, false)

        // Initialize Firebase Auth and Firestore
        auth = FirebaseAuth.getInstance()
        firestore = FirebaseFirestore.getInstance()

        val usernameTextView = view.findViewById<TextView>(R.id.username)
        val emailTextView = view.findViewById<TextView>(R.id.email)
        val passwordTextView = view.findViewById<TextView>(R.id.password)

        // Get the current user
        val currentUser = auth.currentUser

        if (currentUser != null) {
            // Set email from Firebase Auth
            emailTextView.text = currentUser.email

            // Retrieve additional user data from Firestore
            firestore.collection("users").document(currentUser.uid).get()
                .addOnSuccessListener { document ->
                    if (document != null && document.exists()) {
                        // Set the username from the Firestore document
                        usernameTextView.text = document.getString("username")
                    } else {
                        Toast.makeText(context, "User data not found", Toast.LENGTH_SHORT).show()
                    }
                }
                .addOnFailureListener { exception ->
                    Toast.makeText(context, "Error retrieving user data: ${exception.message}", Toast.LENGTH_SHORT).show()
                }

            // For security reasons, do not display the actual password.
            passwordTextView.text = "********"
        } else {
            // Handle the case where the user is not logged in
            Toast.makeText(context, "No authenticated user found", Toast.LENGTH_SHORT).show()
        }

        return view
    }
}
