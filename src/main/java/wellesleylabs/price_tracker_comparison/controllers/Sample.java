package wellesleylabs.price_tracker_comparison.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/access")
public class Sample {

    @GetMapping("/greet")
    public String greet(){
        return "Hey wassup man!!!!";
    }

}
