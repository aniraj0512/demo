package thala.demo.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/")
public class dikshaController {

    @GetMapping("/diksha")
    public String diksha() {
        return "Welcome Diksha";
    }
}
