package com.mycompany.p1_caso6_healthbird_g5;

import controller.GeneralController;
import model.ConexionMongoDB;
import model.UserLogin;
import model.UserRegister;
import ViewMain_m2.MainMenuClient_View;

public class P1_Caso6_HealthBird_G5 {

    public static void main(String[] args) {
        ConexionMongoDB mongo = ConexionMongoDB.getInstance();
        UserLogin viewLoginModel = new UserLogin("", "");
        UserRegister viewRegisterModel = new UserRegister("", "", "", "", "", 0, "");
        MainMenuClient_View menu = new MainMenuClient_View();
        
        GeneralController controller = new GeneralController(mongo, viewLoginModel, viewRegisterModel, menu);
        controller.starView();  
    }
}
