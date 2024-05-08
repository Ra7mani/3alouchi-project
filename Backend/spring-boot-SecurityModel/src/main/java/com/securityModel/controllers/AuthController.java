package com.securityModel.controllers;

import java.util.*;
import java.util.stream.Collectors;

import com.securityModel.models.ERole;
import com.securityModel.payload.request.LoginRequest;
import com.securityModel.payload.request.SignupRequest;
import com.securityModel.payload.request.TokenRefreshRequest;
import com.securityModel.payload.response.JwtResponse;
import com.securityModel.payload.response.MessageResponse;
import com.securityModel.payload.response.TokenRefreshResponse;
import com.securityModel.repository.RoleRepository;
import com.securityModel.repository.UserRepository;
import com.securityModel.security.jwt.JwtUtils;
import com.securityModel.security.services.RefreshTokenService;
import com.securityModel.security.services.UserDetailsImpl;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import jakarta.validation.Valid;

import org.apache.el.parser.Token;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.securityModel.exception.TokenRefreshException;
import com.securityModel.models.RefreshToken;
import com.securityModel.models.Role;
import com.securityModel.models.User;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/auth")
public class AuthController {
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
  RefreshTokenService refreshTokenService;
  @Autowired
  private JavaMailSender emailSender;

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

  @PostMapping("/signup")
  public ResponseEntity<?> registerUser(@Valid @RequestBody SignupRequest signUpRequest) {
    if (userRepository.existsByUsername(signUpRequest.getUsername())) {
      return ResponseEntity.badRequest().body(new MessageResponse("Error: Username is already taken!"));
    }

    if (userRepository.existsByEmail(signUpRequest.getEmail())) {
      return ResponseEntity.badRequest().body(new MessageResponse("Error: Email is already in use!"));
    }

    // Create new user's account
    User user = new User(signUpRequest.getUsername(), signUpRequest.getEmail(),
            encoder.encode(signUpRequest.getPassword()));

    Set<String> strRoles = signUpRequest.getRole();
    Set<Role> roles = new HashSet<>();

    if (strRoles == null) {
      Role userRole = roleRepository.findByName(ERole.ROLE_USER)
              .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
      roles.add(userRole);
    } else {
      strRoles.forEach(role -> {
        switch (role) {
          case "PROVIDER":
            Role adminRole = roleRepository.findByName(ERole.ROLE_Acheteur)
                    .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
            roles.add(adminRole);

            break;
          case "CUSTOMER":
            Role modRole = roleRepository.findByName(ERole.ROLE_Vendeur)
                    .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
            roles.add(modRole);

            break;
          default:
            Role userRole = roleRepository.findByName(ERole.ROLE_USER)
                    .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
            roles.add(userRole);
        }
      });
    }

    user.setRoles(roles);
    userRepository.save(user);

    return ResponseEntity.ok(new MessageResponse("User registered successfully!"));
  }

  @PostMapping("/refreshtoken")
  public ResponseEntity<?> refreshtoken(@Valid @RequestBody TokenRefreshRequest request) {
    String requestRefreshToken = request.getRefreshToken();

    return refreshTokenService.findByToken(requestRefreshToken)
            .map(refreshTokenService::verifyExpiration)
            .map(RefreshToken::getUser)
            .map(user -> {
              String token = jwtUtils.generateTokenFromUsername(user.getUsername());
              return ResponseEntity.ok(new TokenRefreshResponse(token, requestRefreshToken));
            })
            .orElseThrow(() -> new TokenRefreshException(requestRefreshToken,
                    "Refresh token is not in database!"));
  }

  @PostMapping("/signout")
  public ResponseEntity<?> logoutUser() {
    UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    Long userId = userDetails.getId();
    refreshTokenService.deleteByUserId(userId);
    return ResponseEntity.ok(new MessageResponse("Log out successful!"));
  }

  @GetMapping("/confirm")
  public ResponseEntity<?> confirm(@RequestParam String email) {
    User user = userRepository.findByEmail(email);
    if (user == null) {
      return ResponseEntity.badRequest().body(new MessageResponse("Error: User not found!"));
    }
    user.setConfirm(true);
    userRepository.save(user);
    return ResponseEntity.ok(new MessageResponse("user Confirmed successful"));

  }

  //forget password
  @PostMapping("/forgetpassword")
  public HashMap<String, String> resetPassword(String email) throws MessagingException {
    HashMap message = new HashMap();
    User userexisting = userRepository.findByEmail(email);
    if (userexisting == null) {
      message.put("user", "user not found");
      return message;
    }
      UUID token = UUID.randomUUID();
      userexisting.setPasswordResetToken(token.toString());
      userexisting.setId(userexisting.getId());
      String from = "admin@gmail.com";
      String to = userexisting.getEmail();
      MimeMessage messagee = emailSender.createMimeMessage();
      MimeMessageHelper helper = new MimeMessageHelper(messagee);
      helper.setSubject("Complete Registration");
      helper.setFrom(from);
      helper.setTo(to);
      //helper.setText("<HTML><body> <a href\"http://localhost:4200/resetpass/" + userexisting.getPasswordResetToken() + "\">Reset-now</a></body></HTML>",
             // true);
        helper.setText("Votre code est  :  " + userexisting.getPasswordResetToken());
    emailSender.send(messagee);
      userRepository.saveAndFlush(userexisting);
      message.put("user", "user found, check your email");
      return message;
    }


  @PostMapping("/savePassword/{passwordResetToken}")
  public HashMap<String, String> savePassword (@PathVariable String passwordResetToken, String newPassword) {
    User userexisting = userRepository.findByPasswordResetToken(passwordResetToken);
    HashMap message = new HashMap();
    if (userexisting != null) {
      userexisting.setId(userexisting.getId());
      userexisting.setPassword(new BCryptPasswordEncoder().encode(newPassword));
      userexisting.setPasswordResetToken(null);
      userRepository.save(userexisting);
      message.put("resetpassword", "proccesed");
      return message;
    } else {
      message.put("resetpassword", "failed");
      return message;
    }
  }
  @PostMapping("/changePassword")
  public ResponseEntity<?> changePassword( String oldPassword,  String newPassword,  String token) {
    String username = jwtUtils.getUserNameFromJwtToken(token);
    User user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found !"));

    if (!encoder.matches(oldPassword , user.getPassword())) {
      return ResponseEntity.badRequest().body(new MessageResponse("old password is incorrect"));
    }

    if (newPassword.equals(oldPassword)) {
      return ResponseEntity.badRequest().body(new MessageResponse("new password must be different "));
    }

    user.setPassword(new BCryptPasswordEncoder().encode(newPassword));
    userRepository.save(user);

    return ResponseEntity.ok(new MessageResponse("Password changed successfully"));
  }}



