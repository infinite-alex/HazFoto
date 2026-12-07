package com.example.hazfoto.data;

import androidx.room.ColumnInfo;

public class CuvantCuCategorie {


    public long id;
    public String romana;
    public String spaniola;
    @ColumnInfo(name = "categorie_id")
    public long categorieId;
    public String numeCategorie ="";
}
