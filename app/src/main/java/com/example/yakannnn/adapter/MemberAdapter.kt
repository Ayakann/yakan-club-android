package com.example.yakannnn.adapter

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.example.yakannnn.R
import com.example.yakannnn.fragments.AddMemberFragment
import com.example.yakannnn.model.Member
import com.example.yakannnn.model.MemberData

class MemberAdapter(private val members: MutableList<Member>) : RecyclerView.Adapter<MemberAdapter.MemberViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MemberViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item_member, parent, false)
        return MemberViewHolder(view)
    }

    override fun onBindViewHolder(holder: MemberViewHolder, position: Int) {
        val member = members[position]
        holder.fullName.text = member.fullName
        holder.membershipType.text = member.membershipType
        holder.joinDate.text = member.joinDate
        holder.renewalDate.text = member.renewalDate
        holder.membershipFee.text = member.membershipFee

        // Set up click listener for the delete button
        holder.deleteButton.setOnClickListener {
            showDeleteConfirmationDialog(holder.itemView, position)
        }

        // Set up click listener for the edit button
        holder.editButton.setOnClickListener {
            val context = holder.itemView.context
            val fragmentManager = (context as AppCompatActivity).supportFragmentManager
            val addMemberFragment = AddMemberFragment().apply {
                arguments = Bundle().apply {
                    putInt("member_position", position)
                }
            }
            fragmentManager.beginTransaction()
                .replace(R.id.fragment_container, addMemberFragment)
                .addToBackStack(null)
                .commit()
        }
    }

    override fun getItemCount() = members.size

    // Show a confirmation dialog before deleting a member
    private fun showDeleteConfirmationDialog(view: View, position: Int) {
        AlertDialog.Builder(view.context)
            .setTitle("Delete Member")
            .setMessage("Are you sure you want to delete this member?")
            .setPositiveButton("Confirm") { _, _ ->
                MemberData.members.removeAt(position)
                notifyItemRemoved(position)
                notifyItemRangeChanged(position, members.size)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    class MemberViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val fullName: TextView = itemView.findViewById(R.id.full_name)
        val membershipType: TextView = itemView.findViewById(R.id.membership_type)
        val joinDate: TextView = itemView.findViewById(R.id.join_date)
        val renewalDate: TextView = itemView.findViewById(R.id.renewal_date)
        val membershipFee: TextView = itemView.findViewById(R.id.membership_fee)
        val editButton: ImageView = itemView.findViewById(R.id.edit_button)
        val deleteButton: ImageView = itemView.findViewById(R.id.delete_button)
    }
}