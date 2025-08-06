package model;

import view_m1.Login_View;

public class UserLogin extends Person{

    public UserLogin(String user, String password) {
        super(user, password);
    }
    
    public boolean isValid(Login_View viewLogin) {
        isValid = true;
        if (getUser().isEmpty()) {
           viewLogin.lblErrorUserLogin.setText("*campo vacio*");
            System.out.println("CAMPO VACIO");
            isValid = false;
        }
        if (getPassword().isEmpty()) {
            viewLogin.lblErrorPasswordLogin.setText("*campo vacio*");
            System.out.println("CAMPO VACIO");
            isValid = false;
        }
        
        return isValid;
    }
}
