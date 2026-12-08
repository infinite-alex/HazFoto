package com.example.hazfoto.data;

import androidx.room.ColumnInfo;

public class IncercareCuCategorie {


    public long id;
    public long data;
    public int scor;
    public int total;
    @ColumnInfo(name = "categorie_id")
    public long categorieId;
    public String numeCategorie ="";
}
