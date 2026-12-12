package com.example.demo.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.Account;
import com.example.demo.Entity.TransferRecord;
import com.example.demo.Repository.AccountRepository;
import com.example.demo.Repository.TransferRepository;

import jakarta.transaction.Transactional;

@Service
public class TransferService {
    private AccountRepository  accountRepository ;
    private  TransferRepository transferRepository ;
   
    public TransferService(AccountRepository accountRepository, TransferRepository transferRepository) {
        this.accountRepository = accountRepository;
        this.transferRepository = transferRepository;
    }

@Transactional
public void transfer(Long fromeAccountId, Long toAccountId, BigDecimal ammount) {

    Account fromAccount = accountRepository.findById(fromeAccountId)
        .orElseThrow(() -> new RuntimeException("Sender account not found"));

   /*  Account toAccount = accountRepository.findById(toAccountId)
        .orElseThrow(() -> new RuntimeException("Receiver account not found"));
*/

        Account toAccount = accountRepository.findById(toAccountId)
    .orElseThrow(() -> new RuntimeException("user not found"));

    fromAccount.debitAmmount(ammount);
    toAccount.creditAmmount(ammount);

    accountRepository.save(fromAccount);
    accountRepository.save(toAccount);

    transferRepository.save(
        new TransferRecord(fromeAccountId, toAccountId, ammount, LocalDate.now())
    );
}

    
}