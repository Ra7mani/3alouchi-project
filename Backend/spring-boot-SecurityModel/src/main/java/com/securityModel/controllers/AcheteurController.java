package com.securityModel.controllers;

import com.securityModel.models.*;
import com.securityModel.payload.request.LoginRequest;
import com.securityModel.payload.request.SignupRequest;
import com.securityModel.payload.response.JwtResponse;
import com.securityModel.payload.response.MessageResponse;
import com.securityModel.repository.RoleRepository;
import com.securityModel.repository.UserRepository;
import com.securityModel.security.jwt.JwtUtils;
import com.securityModel.security.services.RefreshTokenService;
import com.securityModel.security.services.UserDetailsImpl;
import com.securityModel.service.AcheteurService;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("acheteur")
@CrossOrigin("*")
public class AcheteurController {
    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    UserRepository userRepository;

    @Autowired
    RoleRepository roleRepository;

    @Autowired
    PasswordEncoder encoder;

    @Autowired
    JwtUtils jwtUtils;
    @Autowired
    private JavaMailSender emailSender ;
    @Autowired
    RefreshTokenService refreshTokenService;
    @Autowired
    private AcheteurService acheteurService;

    @PostMapping("/save")
    public ResponceAPIObjet create(@RequestBody Acheteur acheteur){
        return acheteurService.create(acheteur);
    }

    @GetMapping("/getall")
    public ResponceAPI List(){return acheteurService.getAll();}

    @GetMapping("/getbyid/{id}")
    public ResponceAPIObjet getbyid(@PathVariable long id){return acheteurService.getById(id);}

    @PutMapping("/update/{id}")
    public ResponceAPIObjet update(@PathVariable Long id , @RequestBody Acheteur acheteur){
        return acheteurService.update(acheteur,id);
    }
    @DeleteMapping("/delete/{Id}")
    public ResponceAPIObjet delete(@PathVariable Long Id) {

        return acheteurService.delete(Id);
    }

    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@Valid @RequestBody SignupRequest signUpRequest) throws MessagingException {
        if (userRepository.existsByUsername(signUpRequest.getUsername())) {
            return ResponseEntity.badRequest().body(new MessageResponse("Error: Username is already taken!"));
        }

        if (userRepository.existsByEmail(signUpRequest.getEmail())) {
            return ResponseEntity.badRequest().body(new MessageResponse("Error: Email is already in use!"));
        }

        // Create new user's account
        Acheteur acheteur = new Acheteur(signUpRequest.getUsername(), signUpRequest.getEmail(),
                encoder.encode(signUpRequest.getPassword()) , signUpRequest.getImage() , signUpRequest.getAge() , signUpRequest.getAdress());

        Set<String> strRoles = signUpRequest.getRole();
        Set<Role> roles = new HashSet<>();


        Role modRole = roleRepository.findByName(ERole.ROLE_Acheteur)
                .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
        roles.add(modRole);


        acheteur.setRoles(roles);
        acheteurService.create(acheteur);

        String from = "admin@gmail.com";
        String to = signUpRequest.getEmail();

        MimeMessage message = emailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message);
        helper.setSubject("Complete Registration!");
        helper.setFrom(from);
        helper.setTo(to);
        helper.setText("<html><body><a href=\"http://localhost:8085/api/auth/confirm?email="
                + signUpRequest.getEmail() + "\" style=\"background-color: red; color: white; " +
                "padding: 5px 10px; text-decoration: none; border-radius: 4px;\">VERIFY</a></body></html>", true);
        emailSender.send(message);

        return ResponseEntity.ok(new MessageResponse("Acheteur registered successfully , verifier votre email"));
    }

    @PostMapping("/signin")
    public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {

        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));
        Optional<User> optionalUser = userRepository.findByUsername(loginRequest.getUsername());
        if(optionalUser.get().isConfirm()==true){
            SecurityContextHolder.getContext().setAuthentication(authentication);

            UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

            String jwt = jwtUtils.generateJwtToken(userDetails);

            List<String> roles = userDetails.getAuthorities().stream().map(item -> item.getAuthority())
                    .collect(Collectors.toList());

            RefreshToken refreshToken = refreshTokenService.createRefreshToken(userDetails.getId());

            return ResponseEntity.ok(new JwtResponse(jwt, refreshToken.getToken(), userDetails.getId(),
                    userDetails.getUsername(), userDetails.getEmail(), roles));
        }else{
            throw new RuntimeException("User not confirmed");
        }}

    @PostMapping("/signout")
    public ResponseEntity<?> logoutUser() {
        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Long userId = userDetails.getId();
        refreshTokenService.deleteByUserId(userId);
        return ResponseEntity.ok(new MessageResponse("Log out successfully!"));
    }

}
