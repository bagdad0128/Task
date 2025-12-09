package domain.gamelogic.controller

import domain.gamelogic.dto.JoinRequestdto
import domain.gamelogic.service.Service
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController


@RestController
class Controller(val service: Service) {
    @PostMapping("/join")
    fun join(@RequestBody request: JoinRequestdto){
        return service.join(request)
    }
}