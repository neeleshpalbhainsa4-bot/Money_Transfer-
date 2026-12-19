package com.example.demo.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.example.demo.Entity.TransferRecord;
import com.example.demo.Service.TransferService;


    @RestController
@RequestMapping("/api/transfer")
@CrossOrigin(origins = "http://localhost:5173")
public class TransferController {

    TransferService transferService;

    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    @PostMapping
    public ResponseEntity<String> transferAmount(
            @RequestBody TransferRecord record) throws Throwable {

        transferService.transfer(record.getFromeAccountId(),
                record.getToAccountId(),
                record.getAmmount());

        return ResponseEntity.ok("DONE");
    }
}
    

