package com.example.JwtSecurityProject.Controller;


import com.example.JwtSecurityProject.DTO.AuthResponse;
import com.example.JwtSecurityProject.DTO.UserDTO;

import com.example.JwtSecurityProject.Exception.UserNotFound;

import com.example.JwtSecurityProject.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class UserController
{
    private  final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserDTO> registerUser(@Valid @RequestBody UserDTO userDTO){
        UserDTO user=userService.registerUser(userDTO);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestParam String email, @RequestParam String password)
    {

            AuthResponse response = userService.loginUser(email, password);
            return ResponseEntity.ok(response);

    }


    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping()
    public ResponseEntity<List<UserDTO>> allUsers(){
      List<UserDTO> users=userService.getAllUsers();
      return ResponseEntity.ok(users);
    }

    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUser(@PathVariable Long id){
     UserDTO userDTO=userService.getUser(id).orElseThrow(()->new UserNotFound("User With Not Found With ID:"+id));
     return ResponseEntity.ok(userDTO);
    }


    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id){

        Boolean status=userService.deleteUser(id);
        if(status)
        {
            return ResponseEntity.ok("User Deleted Successfully");
        }
        return ResponseEntity.ok("User Not Found");
    }
}
