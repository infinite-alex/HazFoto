package com.example.hazfoto.data;

import androidx.annotation.NonNull;
import androidx.room.Entity;

import androidx.room.PrimaryKey;

@Entity(tableName = "categorii")

public class Categorie {

    @PrimaryKey(autoGenerate = true)
    public long id;
    @NonNull
    public String nume = "";

}
