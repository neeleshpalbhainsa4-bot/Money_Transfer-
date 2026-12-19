package com.example.demo.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Account;
import com.example.demo.Service.AccountService;
import org.springframework.web.bind.annotation.CrossOrigin;

@RestController
@RequestMapping("/api/account")
@CrossOrigin(origins = "http://localhost:5173")
public class AccountController {
     AccountService accountService ;
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }
    @PostMapping 
    public  ResponseEntity<String> creatAccount(@RequestBody Account account){
        accountService.createAccount(account);
        return  ResponseEntity.ok("Done") ;
    }

  

    
}
