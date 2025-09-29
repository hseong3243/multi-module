package org.seong.core.domain

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id

@Entity
class Member(
    email: String,
    password: String,
) {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null
        internal set
    val email: String = email
    var password: String = password
        internal set

    fun changePassword(newPassword: String) {
        require(newPassword.length in 8..16) {
            "패스워드는 8자 이상, 16자 이하여야합니다."
        }
        this.password = newPassword
    }
}
