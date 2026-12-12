package com.example.demo.Entity;




import java.math.BigDecimal;
import java.time.LocalDate;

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
public class TransferRecord {
      @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id ;
private  Long fromeAccountId ;
private Long toAccountId ;
private BigDecimal ammount ;
private  LocalDate transferredAt ;

public TransferRecord(Long fromeAccountId, Long toAccountId, BigDecimal ammount, LocalDate transferredAt) {
    this.fromeAccountId = fromeAccountId;
    this.toAccountId = toAccountId;
    this.ammount = ammount;
    this.transferredAt = transferredAt;
}  





    
}