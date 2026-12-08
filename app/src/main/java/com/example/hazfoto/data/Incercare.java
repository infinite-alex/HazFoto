package com.example.hazfoto.data;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity
        (tableName= "incercari", foreignKeys = @ForeignKey
                (entity =Categorie.class,
                        parentColumns = "id",
                        childColumns = "categorie_id",
                        onDelete = ForeignKey.CASCADE),
                indices = @Index("categorie_id"))

public class Incercare {

    @PrimaryKey(autoGenerate = true)
    public long id;
    @ColumnInfo(name = "categorie_id")
    public long categorieId;
    public int scor;
    public int total;
    public long data;


}
