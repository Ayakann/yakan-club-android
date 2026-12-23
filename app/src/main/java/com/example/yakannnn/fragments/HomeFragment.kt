package com.example.yakannnn.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.yakannnn.R
import com.example.yakannnn.adapter.MemberAdapter
import com.example.yakannnn.model.Member
import com.example.yakannnn.model.MemberData

class HomeFragment : Fragment() {

    private lateinit var memberAdapter: MemberAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recycler_view)
        recyclerView.layoutManager = LinearLayoutManager(context)

        // Add sample data if the list is empty
        if (MemberData.members.isEmpty()) {
            createSampleData()
        }

        memberAdapter = MemberAdapter(MemberData.members)
        recyclerView.adapter = memberAdapter

        return view
    }

    private fun createSampleData() {
        MemberData.members.add(Member("John Doe", "Premium", "2023-01-15", "2024-01-15", "$50"))
        MemberData.members.add(Member("Jane Smith", "Standard", "2023-03-20", "2024-03-20", "$30"))
        MemberData.members.add(Member("Peter Jones", "Premium", "2023-05-10", "2024-05-10", "$50"))
    }
}