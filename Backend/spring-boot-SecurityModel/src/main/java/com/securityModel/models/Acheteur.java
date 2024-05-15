package com.securityModel.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;

import java.util.Date;
import java.util.List;

@Entity
public class Acheteur extends User{
    @OneToMany(mappedBy = "acheteur" , cascade = CascadeType.ALL)
    private List<Order> orderList;
    @JsonIgnore
    public List<Order> getOrderList() {
        return orderList;
    }

    public void setOrderList(List<Order> orderList) {
        this.orderList = orderList;
    }

    public Acheteur(String username, String email, String password, List<Order> orderList) {
        super(username, email, password);
        this.orderList = orderList;
    }

    public Acheteur(String username, String email, String password, String image, Date age, String adress) {
        super(username, email, password, image, age, adress);
    }

    public Acheteur() {
    }

    public Acheteur(String username, String email, String password) {
        super(username, email, password);
    }


}
