package uz.pdp.controller;

import lombok.Getter;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class homeController {
    @GetMapping("/")
    public String hi(){
        return "Hello World";
    }
    @PreAuthorize("hasAllRoles('ADMIN')")
    @GetMapping("/admin")
    public String admin(){
        return "/admin";
    }
    @PreAuthorize("hasAllRoles('ADMIN','MANAGER')")
    @GetMapping("/manager")
    public String manager(){
        return "/manager";
    }
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/user")
    public String user(){
        return "/user";
    }

}
