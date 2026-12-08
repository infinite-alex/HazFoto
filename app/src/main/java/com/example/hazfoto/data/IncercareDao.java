package com.example.hazfoto.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface IncercareDao {
    @Query("INSERT INTO incercari (categorie_id,scor, total, data) VALUES (:categorieId, :scor, :total, :data)")
    void adaugaIncercare(long categorieId, int scor,int total, long data);

    @Query("SELECT incercari.*, categorii.nume AS numeCategorie FROM incercari JOIN categorii ON incercari.categorie_id=categorii.id ORDER BY incercari.data DESC")
    List<IncercareCuCategorie> incercucat();
}
