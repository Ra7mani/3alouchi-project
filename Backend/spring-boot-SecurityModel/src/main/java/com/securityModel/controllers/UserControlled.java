package com.securityModel.controllers;

import com.securityModel.models.User;
import com.securityModel.service.UserService;
import com.securityModel.utils.StorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("users")
public class UserControlled {
    @Autowired
    private UserService userService;
    @Autowired
    private StorageService storageService;
    @PostMapping("/save")
    public User create_user(@RequestBody User user)
    {

        return userService.create(user);
    }
    @PostMapping("/save_img")
    public User create_user_img( User user , @RequestParam ("file") MultipartFile file)
    {
        String image=storageService.store(file);
        user.setImage(image);
        return userService.create(user);
    }
    @GetMapping("/getall")
    public List<User> userList(){
        return userService.getAll();

    }
    @GetMapping("/getbyid/{id}")
    public User getbyid(@PathVariable Long id){

        return userService.getById(id);
    }
    @PutMapping("/update/{id}")
    public  User update(@PathVariable Long id , @RequestBody User user){
        User u=userService.getById(id);
        if(u != null)
        {
            user.setId(id);
            return userService.update(user);
        }
        else
        {
            throw new RuntimeException("Id not found !");
        }

    }
    @DeleteMapping("/delete/{id}")
    public HashMap<String , String> delete(@PathVariable Long id){
        HashMap message = new HashMap();
        User u = userService.getById(id);
        try {
            if(u != null)
            {
                userService.delete(id);
                message.put("etat", "User deleted");
            }
            return message;
        }
        catch (Exception e) {
            message.put("etat","User not deleted");
            return message;
        }
    }
}
