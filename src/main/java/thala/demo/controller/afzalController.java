package thala.demo.controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
@RestController
@RequestMapping("/")
public class afzalController {
    @GetMapping("/afzal")
    public String afzal(){
        return "Welcome Afzal";
    }
}
