package com.scaler.splitwisefeb6.models;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity(name = "users_tbl")
public class User extends BaseModel
{
    private String name;
    private String phoneNumber;
    private String password;
}
