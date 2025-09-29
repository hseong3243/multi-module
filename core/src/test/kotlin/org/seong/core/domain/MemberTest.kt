package org.seong.core.domain

import org.assertj.core.api.Assertions
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.catchException
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

class MemberTest {

    @Test
    @DisplayName("회원의 비밀번호는 8자 이상, 16자 이하여야합니다.")
    fun memberTest() {
        // given
        val member = Member(
            "email",
            "password",
        )

        // when
        member.changePassword("newPassword")

        // then
        assertThat(member.password).isEqualTo("newPassword")
    }

    @Test
    @DisplayName("회원의 비밀번호가 범위를 벗어나면 예외를 던집니다.")
    fun exceptionTest() {
        // given
        val member = Member(
            "email",
            "password",
        )

        // when
        val result = catchException { member.changePassword("asdf") }

        // then
        assertThat(result).isInstanceOf(IllegalArgumentException::class.java)
    }
}
