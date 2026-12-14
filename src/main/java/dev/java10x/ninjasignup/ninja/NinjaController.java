package dev.java10x.ninjasignup.ninja;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ninjas")
public class NinjaController {

    @GetMapping("/greetings")
    public String greetings() {
        return "Hello!";
    }

    //CRUD operations

    //create ninja (CREATE)
    @PostMapping("/create")
    public String addNinja() {
        return "Ninja Created";
    }

    //list all ninjas (READ)
    @GetMapping("/list")
    public String findAllNinjas() {
        return "All Ninjas";
    }

    //find ninja by id
    @GetMapping("/id")
    public String findNinjaById() {
        return "Ninja By Id";
    }

    //update ninja data (UPDATE)
    @PutMapping("/id")
    public String updateNinja() {
        return "Ninja Updated";
    }

    //delete ninja (DELETE)
    @DeleteMapping("/id")
    public String deleteNinja() {
        return "Ninja Deleted";
    }

}
