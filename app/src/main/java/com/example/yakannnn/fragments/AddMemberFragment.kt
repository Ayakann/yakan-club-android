package com.example.yakannnn.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.fragment.app.Fragment
import com.example.yakannnn.R
import com.example.yakannnn.model.Member
import com.example.yakannnn.model.MemberData

class AddMemberFragment : Fragment() {

    private var memberPosition: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            memberPosition = it.getInt("member_position", -1)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_add_member, container, false)

        val backButton = view.findViewById<ImageView>(R.id.back_button)
        val fullNameEditText = view.findViewById<EditText>(R.id.full_name)
        val membershipTypeEditText = view.findViewById<EditText>(R.id.membership_type)
        val joinDateEditText = view.findViewById<EditText>(R.id.join_date)
        val renewalDateEditText = view.findViewById<EditText>(R.id.renewal_date)
        val membershipFeeEditText = view.findViewById<EditText>(R.id.membership_fee)
        val saveButton = view.findViewById<Button>(R.id.save_button)

        // If editing, pre-fill the input fields with the member's data
        if (memberPosition != -1) {
            val member = MemberData.members[memberPosition]
            fullNameEditText.setText(member.fullName)
            membershipTypeEditText.setText(member.membershipType)
            joinDateEditText.setText(member.joinDate)
            renewalDateEditText.setText(member.renewalDate)
            membershipFeeEditText.setText(member.membershipFee)
        }

        backButton.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        saveButton.setOnClickListener {
            val fullName = fullNameEditText.text.toString()
            val membershipType = membershipTypeEditText.text.toString()
            val joinDate = joinDateEditText.text.toString()
            val renewalDate = renewalDateEditText.text.toString()
            val membershipFee = membershipFeeEditText.text.toString()

            // Validate all fields
            if (fullName.isEmpty()) {
                fullNameEditText.error = "Full Name is required"
                return@setOnClickListener
            }

            if (membershipType.isEmpty()) {
                membershipTypeEditText.error = "Membership Type is required"
                return@setOnClickListener
            }

            if (joinDate.isEmpty()) {
                joinDateEditText.error = "Join Date is required"
                return@setOnClickListener
            }

            if (renewalDate.isEmpty()) {
                renewalDateEditText.error = "Renewal Date is required"
                return@setOnClickListener
            }

            if (membershipFee.isEmpty()) {
                membershipFeeEditText.error = "Membership Fee is required"
                return@setOnClickListener
            }

            val member = Member(fullName, membershipType, joinDate, renewalDate, membershipFee)

            // If editing, update the existing member; otherwise, add a new one
            if (memberPosition != -1) {
                MemberData.members[memberPosition] = member
            } else {
                MemberData.members.add(member)
            }

            parentFragmentManager.popBackStack()
        }

        return view
    }
}