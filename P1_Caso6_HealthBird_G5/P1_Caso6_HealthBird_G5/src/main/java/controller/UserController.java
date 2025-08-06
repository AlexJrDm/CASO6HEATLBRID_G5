package controller;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.ConexionMongoDB;
import model.UserLogin;
import model.UserRegister;
import org.bson.Document;
import org.bson.types.ObjectId;

public class UserController {
    UserLogin login;
    UserRegister regist;
    ConexionMongoDB mongo;
    
    public UserController (UserLogin login, UserRegister regist, ConexionMongoDB mongo) {
        this.login = login;
        this.regist = regist;
        this.mongo = mongo;
    }
    
    public boolean login(String user, String password) {
        Document filter = new Document("User",user);
        List<Document> resultados = mongo.readDocument(filter);
        if (resultados != null && !resultados.isEmpty()) {
            String storePassword = resultados.get(0).getString("Password");
            if (storePassword.equals(password)) {
                System.out.println("Inicio sesión exitoso para: "+user);
                return true;
            } else {
                System.out.println("[ERROR] *contrasenia incorrecta*");
                return false;
            }
        } else {
            System.out.println("[ERROR] *inicio de sesión inválido*");            
            return false;
        }
    }
    
    public String registUser(UserRegister user) {
        Document filter = new Document("LastNames", user.getLastNames());
        List<Document> resultados = mongo.readDocument(filter);

        if (resultados != null && !resultados.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ya existe un usuario registrado con esta cedula (DNI).", "Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }

        Document doc = new Document("Names", user.getNames())
                .append("LastNames", user.getLastNames())
                .append("User", user.getUser())
                .append("Email", user.getEmail() + user.getEmailAddress())
                .append("Password", user.getPassword())
                .append("Products", new ArrayList<>());

        if (mongo.saveDocument(doc)) {
            ObjectId userId = (ObjectId) doc.get("_id");
            System.out.println("[INFO] Usuario registrado: " + user.getUser() + ", ID: " + userId.toHexString());
            return userId.toHexString();
        } else {
            System.out.println("[ERROR] Error al registrar el usuario: " + user.getUser());
            return null;
        }
    }
}
