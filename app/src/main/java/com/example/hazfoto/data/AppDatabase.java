package com.example.hazfoto.data;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

@Database (entities = {User.class, Categorie.class}, version = 2, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase instance;
    public abstract UserDao userDao();
    public abstract CategorieDao categorieDao();
    public static synchronized AppDatabase getInstance(Context context){
        if (instance == null ){
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "hazfoto_database")
                    .addMigrations(MIGRARE_1_2)
                    .build();}
        return instance;
    }
    public static final Migration MIGRARE_1_2 = new Migration(1, 2) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase db) {
            db.execSQL("CREATE TABLE categorii (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, nume TEXT NOT NULL)");
        }
    };
}
