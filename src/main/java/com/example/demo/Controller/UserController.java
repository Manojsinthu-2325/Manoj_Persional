package com.example.demo.Controller;


import com.example.demo.Dto.UserDto;
import com.example.demo.Entity.UserEntity;
import com.example.demo.Service.UserService;
import com.example.demo.StandardResponse.StandardResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;



@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/Create")
    public ResponseEntity<StandardResponse> createUser(@RequestBody UserDto userDto) {
       try{
           UserEntity CreateUser = userService.createUser(userDto);
           return ResponseEntity.ok(
                new StandardResponse("success", "User created successfully", CreateUser, 2000)
           );
     }
       catch(Exception e){
           UserEntity CreateUser = userService.createUser(userDto);
           return ResponseEntity.ok(
                   new StandardResponse("Error", "User Creation Failed", null, 4000)
           );
       }

       }
    @GetMapping("/Get_All_Users")
    public ResponseEntity<StandardResponse> Get_All_Users(@RequestBody List<UserDto> userDtos) {
        try{
            List<UserEntity> Get_users = userService.Get_All_Users(userDtos);
            return ResponseEntity.ok(
                    new StandardResponse("success", "Users Get successfully", Get_users, 2000)
            );
        }
        catch(Exception e){
            return ResponseEntity.ok(
                    new StandardResponse("Error", "Users Get Failed", null, 4000)
            );
        }

    }
    @PutMapping("/Update_User/{id}")
    public ResponseEntity<StandardResponse> updateUser(@PathVariable Long id, @RequestBody UserDto userDto) {
        try{
            UserEntity Updateuser = userService.Updateuser(userDto);
            return ResponseEntity.ok(
                    new StandardResponse("success", "User updated successfully", Updateuser, 2000)
            );
        }
        catch(Exception e){
            UserEntity Updateuser = userService.Updateuser(userDto);
            return ResponseEntity.ok(
                    new StandardResponse("Error", "User Updation Failed", null, 4000)
            );
        }

    }
    @DeleteMapping("/Delete_User/{id}")
    public ResponseEntity<StandardResponse> deleteUser(@PathVariable Long id) {
        try{
            userService.deleteUser(id);
            return ResponseEntity.ok(
                    new StandardResponse("success", "User deleted successfully", null, 2000)
            );
        }
        catch(Exception e){
            return ResponseEntity.ok(
                    new StandardResponse("Error", "User Deletion Failed", null, 4000)
            );
        }
    }

}



