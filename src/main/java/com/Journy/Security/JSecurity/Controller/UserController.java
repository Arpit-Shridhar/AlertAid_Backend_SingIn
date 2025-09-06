package com.Journy.Security.JSecurity.Controller;

import com.Journy.Security.JSecurity.Model.HelpInvitation;
import com.Journy.Security.JSecurity.Model.HelpRequestProviderInvitation;
import com.Journy.Security.JSecurity.Model.ServiceProvider;
import com.Journy.Security.JSecurity.Service.MyUserDetailsService;
import com.Journy.Security.JSecurity.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;


@RestController
public class UserController {

    @Autowired
    private UserService service;

    private MyUserDetailsService myUserDetailsService;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody ServiceProvider user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        ServiceProvider savedUser = service.saveUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }

    @GetMapping("/welcome")
    public String welcome() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName(); // Get the username

        return "Welcome, " + username + "!";
    }

    @PostMapping("/Invitation")
    public ResponseEntity<?> Invitation(@RequestBody HelpInvitation invitation){

        System.out.println("---------------->"+invitation);

        HelpRequestProviderInvitation respons = service.handleHelpRequestSubmission(invitation);

        System.out.println("---------------->"+respons);

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(respons);
    }

}
