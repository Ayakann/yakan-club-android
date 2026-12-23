package com.example.yakannnn.model

data class Member(
    val fullName: String,
    val membershipType: String,
    val joinDate: String,
    val renewalDate: String,
    val membershipFee: String
)

object MemberData {
    val members = mutableListOf<Member>()
}