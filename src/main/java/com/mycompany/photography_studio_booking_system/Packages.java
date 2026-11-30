package com.mycompany.photography_studio_booking_system;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "Packages")
public class Packages {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "package_id")
    private int pack_id;
    
    @Column(name = "package_type",length = 50)
    private String pack_type;
    
    @Column(name = "package_price", precision = 10, scale = 2, nullable = false)
    private BigDecimal basePrice;
    
//--------------------------------Setters,Getters & Constractors----------------------------------------------------------------
   
    public Packages() {}

    public Packages(String pack_type, BigDecimal basePrice) {
       
        this.pack_type = pack_type;
        this.basePrice = basePrice;
    }

    public int getPack_id() {
        return pack_id;
    }

    public void setPack_id(int pack_id) {
        this.pack_id = pack_id;
    }

    public String getPack_type() {
        return pack_type;
    }

    public void setPack_type(String pack_type) {
        this.pack_type = pack_type;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(BigDecimal basePrice) {
        this.basePrice = basePrice;
    }
    
    
    
}
