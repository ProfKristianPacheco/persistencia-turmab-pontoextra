package com.example.agendasqlite;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.ArrayList;
import java.util.List;
@Dao
public interface ContatoDAO {
    @Insert
    void insertContato(Contato contato);
    @Delete
    void deleteContato(Contato contato);
    @Update
    void updateContato(Contato contato);
    @Query("SELECT * FROM contatos")
    List<Contato> getAllContatos();
    @Query("SELECT * FROM contatos ORDER BY id DESC LIMIT 1")
    Contato getUltimoContato();
}
