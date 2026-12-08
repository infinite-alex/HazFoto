package com.example.hazfoto.data;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

@Database (entities = {User.class, Categorie.class, Cuvant.class, Incercare.class}, version = 4, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase instance;
    public abstract UserDao userDao();
    public abstract CategorieDao categorieDao();
    public abstract CuvantDao cuvantDao();
    public abstract IncercareDao incercareDao();

    public static synchronized AppDatabase getInstance(Context context){
        if (instance == null ){
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "hazfoto_database")
                    .addMigrations(MIGRARE_1_2)
                    .addMigrations(MIGRARE_2_3)
                    .addMigrations(MIGRARE_3_4)
                    .build();}
        return instance;
    }
    public static final Migration MIGRARE_1_2 = new Migration(1, 2) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase db) {
            db.execSQL("CREATE TABLE categorii (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, nume TEXT NOT NULL)");
        }
    };
    public static final Migration MIGRARE_2_3 = new Migration(2, 3) {

        @Override
        public void migrate(@NonNull SupportSQLiteDatabase db) {
            db.execSQL("CREATE TABLE IF NOT EXISTS cuvinte (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL," +
                    " romana TEXT NOT NULL, spaniola TEXT NOT NULL, " +
                    "categorie_id INTEGER NOT NULL, FOREIGN KEY(categorie_id) " +
                    "REFERENCES categorii(id) ON UPDATE NO ACTION ON DELETE CASCADE)");
            db.execSQL("CREATE INDEX IF NOT EXISTS index_cuvinte_categorie_id ON cuvinte (categorie_id)");
        }
    };
    public static final Migration MIGRARE_3_4 = new Migration(3, 4) {

        @Override
        public void migrate(@NonNull SupportSQLiteDatabase db) {
            db.execSQL("CREATE TABLE IF NOT EXISTS incercari (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL," +
                    " scor INTEGER NOT NULL, total INTEGER NOT NULL, " + " data INTEGER NOT NULL," +
                    "categorie_id INTEGER NOT NULL, FOREIGN KEY(categorie_id) " +
                    "REFERENCES categorii(id) ON UPDATE NO ACTION ON DELETE CASCADE)");
            db.execSQL("CREATE INDEX IF NOT EXISTS index_incercari_categorie_id ON incercari (categorie_id)");
        }
    };
}
