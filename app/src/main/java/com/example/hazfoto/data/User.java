package com.example.hazfoto.data;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity (tableName = "users", indices = {@Index(value="email", unique = true)})

public class User{

    @PrimaryKey(autoGenerate = true)
    public long id;

    @NonNull  public String email;
    @NonNull public String passwordHash;
    @NonNull public String salt;

    public User(@NonNull String email, @NonNull String passwordHash, @NonNull String salt){
        this.email=email;
        this.passwordHash=passwordHash;
        this.salt=salt;
    }

}
