package com.example.hazfoto.data;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity
        (tableName= "cuvinte", foreignKeys = @ForeignKey
        (entity =Categorie.class,
                parentColumns = "id",
                childColumns = "categorie_id",
                onDelete = ForeignKey.CASCADE),
        indices = @Index("categorie_id"))

public class Cuvant {

    @PrimaryKey(autoGenerate = true)
    public long id;
    @NonNull
    public String romana = "";
    @NonNull
    public String spaniola = "";
    @ColumnInfo(name = "categorie_id")
    public long categorieId;
}
