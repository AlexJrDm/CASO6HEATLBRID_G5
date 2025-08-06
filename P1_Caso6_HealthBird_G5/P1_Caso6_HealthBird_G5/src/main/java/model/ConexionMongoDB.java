package model;

import com.mongodb.MongoException;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;

public class ConexionMongoDB {
    public static ConexionMongoDB instance;
    public MongoDatabase db;
    public static MongoCollection<Document> collection;
    public final String nameCollection = "Health Bird";
    public final String dataBaseName = "Users";
    public final String nameServer = "mongodb://localhost:27017";
    public MongoClient mongoClient;
    
    private ConexionMongoDB() {
        mongoClient = MongoClients.create(nameServer);
        db = mongoClient.getDatabase(dataBaseName);
        if (!db.listCollectionNames().into(new ArrayList<>()).contains(nameCollection)) {
            db.createCollection(nameCollection);
        }
    }
    
    public static ConexionMongoDB getInstance() {
        if (instance == null) {
            instance = new ConexionMongoDB();
        }
        return instance;
    }
    
    public MongoDatabase getDatabase() {
        if (db == null) {
            db = mongoClient.getDatabase(nameCollection);
        }
        return db;
    }
    
    public MongoDatabase createConnection() {
        try {
            db = getDatabase();
            return db;
        } catch (MongoException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public boolean saveDocument(Document doc) {
        try {
            MongoDatabase db = createConnection();
            if (db != null) {
                MongoCollection<Document> collection= db.getCollection(nameCollection);
                collection.insertOne(doc);
                return true;
            }
        } catch (MongoException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public List<Document> readDocument(Document doc) {
        ArrayList<Document> results = new ArrayList<>();
        try {
            MongoDatabase db = createConnection();
            MongoCollection<Document> collection = db.getCollection(nameCollection);
            results = collection.find(doc).into(results);
            return results;
        }catch(MongoException e) {
            e.printStackTrace();
        }
        return null;
    }
    
 }
