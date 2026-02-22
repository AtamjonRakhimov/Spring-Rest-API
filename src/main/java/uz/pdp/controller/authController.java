package uz.pdp.controller;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import uz.pdp.config.JwtTokenUtil;
import uz.pdp.dto.TokenRequest;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class authController {
    private final UserDetailsService  userDetailsService;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenUtil jwtTokenUtil;

    public authController(UserDetailsService userDetailsService,
                          PasswordEncoder passwordEncoder,
                          JwtTokenUtil jwtTokenUtil) {
        this.userDetailsService = userDetailsService;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenUtil = jwtTokenUtil;
    }

    @PostMapping("/token")
    public Map<String, String> token(@RequestBody TokenRequest tokenRequest){
        String userName = tokenRequest.userName();
        String password = tokenRequest.password();
        UserDetails userDetails = userDetailsService.loadUserByUsername(userName);

        if (!passwordEncoder.matches(password, userDetails.getPassword())) {
            throw new BadCredentialsException("Bad credentials");
        }

        String token = jwtTokenUtil.generateToken(userName);
        return Map.of("token", token);
    }
}
