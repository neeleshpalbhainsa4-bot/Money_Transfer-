package com.example.demo.Entity;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity

public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id  ;
private  String name ;
private  BigDecimal balanace ;
    
public void debitAmmount(BigDecimal ammount){
    if( ammount == null || ammount.signum() <= 0 ){
        throw new IllegalArgumentException(
            " Ammount must be positive") ; 
    }

    if(balanace.compareTo(ammount)<0){
        throw new RuntimeException(" Insufficient balance") ;

    }
    balanace = balanace.subtract(ammount);
}
public  void creditAmmount( BigDecimal ammount){
    if( ammount == null || ammount.signum() <= 0 ){
        throw new IllegalArgumentException(
            " Ammount must be positive") ; 
    }
  balanace = balanace.add(ammount) ; 
}
}