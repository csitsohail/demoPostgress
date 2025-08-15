package com.example.demoPostgress.controller;


import com.example.demoPostgress.entity.User;
import com.example.demoPostgress.service.DemoServiceimpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/Demo")
@SecurityRequirement(name = "Sohail")
public class Democontroller {
    @Autowired
    private DemoServiceimpl demoServiceimpl;

    @Operation(
            tags = "Post Books",
            description = "Post All Books",
            responses ={

             @ApiResponse(
                    description = "Success",
                    responseCode = "200"
            )
            }
    )

      @PostMapping
    public ResponseEntity<User> save(@RequestBody User user){
         User saved = demoServiceimpl.save(user);
         return new ResponseEntity<>(saved,HttpStatus.CREATED);
      }
}
