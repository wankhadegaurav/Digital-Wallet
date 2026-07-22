package com.TechPulse.Wallet.Model;

import java.math.BigDecimal;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="wallet")
@Getter
@Setter
@NoArgsConstructor
public class Wallet 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private BigDecimal balance = BigDecimal.ZERO;

    @Version
    private Long version;

    @OneToOne
    @JoinColumn(name="user_id",nullable =  false)
    private User user;

    @OneToMany(mappedBy = "fromWallet")
    private List<Transaction> sentTransactions;

    @OneToMany(mappedBy = "toWallet")
    private List<Transaction> receivedTransactions;
    
    
}
