package com.mycompany.presensia.repository;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import java.util.logging.Level;
import java.util.logging.Logger;

public class BaseRepository {
    protected static final String CONNECTION_STRING = "mongodb://localhost:27017";
    protected static final String DATABASE_NAME = "presensia_db";
    
    protected static MongoClient mongoClient;
    protected static MongoDatabase database;

    public static void initialize() {
        // Mematikan log MongoDB yang terlalu ramai di console
        Logger.getLogger("org.mongodb.driver").setLevel(Level.SEVERE);
        
        try {
            if (mongoClient == null) {
                mongoClient = MongoClients.create(CONNECTION_STRING);
                database = mongoClient.getDatabase(DATABASE_NAME);
                System.out.println("------------------------------------------");
                System.out.println("BERHASIL TERHUBUNG KE DATABASE MONGODB!");
                System.out.println("Database: " + DATABASE_NAME);
                System.out.println("------------------------------------------");
            }
        } catch (Exception e) {
            System.err.println("Gagal koneksi ke MongoDB: " + e.getMessage());
        }
    }
}