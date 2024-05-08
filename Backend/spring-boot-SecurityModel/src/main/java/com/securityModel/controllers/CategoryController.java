package com.securityModel.controllers;

import com.securityModel.models.Acheteur;
import com.securityModel.models.Category;
import com.securityModel.models.ResponceAPI;
import com.securityModel.models.ResponceAPIObjet;
import com.securityModel.repository.RoleRepository;
import com.securityModel.repository.UserRepository;
import com.securityModel.security.jwt.JwtUtils;
import com.securityModel.security.services.RefreshTokenService;
import com.securityModel.service.AcheteurService;
import com.securityModel.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("category")
@CrossOrigin("*")
public class CategoryController {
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
    private CategoryService categoryService;

    @PostMapping("/save")
    public ResponceAPIObjet create(@RequestBody Category category){
        return categoryService.create(category);
    }
    @GetMapping("/getall")
    public ResponceAPI List(){return categoryService.getAll();}

    @GetMapping("/getbyid/{id}")
    public ResponceAPIObjet getbyid(@PathVariable long id){return categoryService.getById(id);}

    @PutMapping("/update/{id}")
    public ResponceAPIObjet update(@PathVariable Long id , @RequestBody Category category){
        return categoryService.update(category,id);
    }
    @DeleteMapping("/delete/{Id}")
    public ResponceAPIObjet delete(@PathVariable Long Id) {

        return categoryService.delete(Id);
    }
}
