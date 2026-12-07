package com.example.hazfoto.data;

import androidx.room.Dao;
import androidx.room.Query;

import java.util.List;

@Dao
public interface CategorieDao {

    @Query("INSERT INTO categorii (nume) VALUES (:nume)")
    void adaugaCategorie(String nume);

    @Query("SELECT * FROM categorii ORDER BY nume")
    List<Categorie> listaCategorii();

    @Query("UPDATE categorii SET nume = :nume WHERE id = :id")
    int updateCategorie(long id, String nume);

    @Query("DELETE FROM categorii WHERE id = :id")
    int deleteCategorie(long id);
}