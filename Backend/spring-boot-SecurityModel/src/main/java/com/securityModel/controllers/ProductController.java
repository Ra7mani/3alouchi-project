package com.securityModel.controllers;

import com.securityModel.models.Order;
import com.securityModel.models.Product;
import com.securityModel.models.ResponceAPI;
import com.securityModel.models.ResponceAPIObjet;
import com.securityModel.repository.RoleRepository;
import com.securityModel.repository.UserRepository;
import com.securityModel.security.jwt.JwtUtils;
import com.securityModel.security.services.RefreshTokenService;
import com.securityModel.service.OrderService;
import com.securityModel.service.ProductService;
import com.securityModel.utils.StorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("product")
@CrossOrigin("*")
public class ProductController {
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
    private ProductService productService;
    @Autowired
    private StorageService storageService;

    @PostMapping("/save")
    public ResponceAPIObjet create(@RequestBody Product product){
        return productService.create(product);
    }
    @PostMapping(path = "/saveimg" , consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponceAPIObjet createWithImage( @RequestBody Product product, @RequestParam("file") MultipartFile file) {
        return productService.createimg(product, file);
    }
    @GetMapping("/getall")
    public ResponceAPI List(){return productService.getAll();}

    @GetMapping("/getbyid/{id}")
    public ResponceAPIObjet getbyid(@PathVariable long id){return productService.getById(id);}

    @PutMapping("/update/{id}")
    public ResponceAPIObjet update(@PathVariable Long id , @RequestBody Product product){
        return productService.update(product,id);
    }
    @DeleteMapping("/delete/{Id}")
    public ResponceAPIObjet delete(@PathVariable Long Id) {

        return productService.delete(Id);
    }
}
