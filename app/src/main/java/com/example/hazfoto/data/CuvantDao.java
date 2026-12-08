package com.example.hazfoto.data;

import androidx.room.Dao;

import androidx.room.Query;

import java.util.List;
@Dao
public interface CuvantDao {
    @Query("INSERT INTO cuvinte (romana, spaniola, categorie_id) VALUES (:romana, :spaniola, :categorieId)")
    void adaugaCuvant(String romana, String spaniola, long categorieId);

    @Query("UPDATE cuvinte SET romana = :romana, spaniola = :spaniola, categorie_id = :categorieId WHERE id = :id")
    int updateCuvant(long id, String romana, String spaniola, long categorieId);

    @Query("DELETE FROM cuvinte WHERE id = :id")
    int deleteCuvant(long id);

    @Query("SELECT cuvinte.*, categorii.nume AS numeCategorie FROM cuvinte JOIN categorii ON cuvinte.categorie_id=categorii.id ORDER BY categorii.nume, cuvinte.romana")
    List<CuvantCuCategorie> cuvcat();

    @Query("SELECT * FROM cuvinte WHERE categorie_id = :categorieId ORDER BY RANDOM() LIMIT 10")
    List<Cuvant> quiz(long categorieId);
}
