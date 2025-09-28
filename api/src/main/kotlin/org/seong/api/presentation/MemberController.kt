package org.seong.api.presentation

import org.seong.core.service.MemberService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class MemberController(
    private val memberService: MemberService,
) {

    @GetMapping("/hello")
    fun hello() {
        this.memberService.test()
    }
}
