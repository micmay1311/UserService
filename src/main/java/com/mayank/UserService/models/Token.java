package com.mayank.UserService.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Token extends BaseModel{

    private String value;
    @ManyToOne
    private User user;
    private long createdAt;
    private long expiryAt;

}
