package model;

import view_m1.RegisterJFrame;

public class UserRegister extends Person{
    private String names;
    private String lastNames;
    private String email;
    private String emailAddress;
    private int age;
    
    public UserRegister(String names, String lastNames, String user, String email, String emailAddress, int age, String password) {
        super(user, password);
        this.names = names;
        this.lastNames = lastNames;
        this.email = email;
        this.emailAddress = emailAddress;
        this.age = age;
    }

    public String getNames() {
        return names;
    }

    public void setNames(String names) {
        this.names = names;
    }

    public String getLastNames() {
        return lastNames;
    }

    public void setLastNames(String lastNames) {
        this.lastNames = lastNames;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
    
    public boolean isValid(RegisterJFrame registValid) {
        isValid = true;
        if (getNames().isEmpty()) {
            registValid.lblErrorNames.setText("*campo obligatorio*");
            isValid = false;
        } else if (!getNames().matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
            registValid.lblErrorNames.setText("*debe contener solo letras*");
            isValid = false;
        } else {
            registValid.lblErrorNames.setText("");
            isValid = true;
        }
        
        if (getLastNames().isEmpty()) {
            registValid.lblErrorLastNames.setText("*campo obligatorio*");
            isValid = false;
        }
        if (!getLastNames().matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
            registValid.lblErrorLastNames.setText("");
            isValid = false;
        }
        if (getUser().isEmpty()) {
            registValid.lblUserName.setText("*campo obligatorio*");
            isValid = false;
        } else if (getUser().length() < 5 || getUser().length() > 12) {
            registValid.lblUserName.setText("*debe contener entre 5-12 caracteres*");
            isValid = false;
        }
        if (getEmail().isEmpty()) {
            registValid.lblErrorEmail.setText("*campo obligatorio*");
            isValid = false;
        } else if (getEmailAddress().equals("@email.com")) {
            registValid.lblErrorEmail.setText("*seleccione una direccion email*");
            isValid = false;
        }
        if (getAge() < 16) {
            registValid.lblErrorAge.setText("*pacientes mayores a 12* anios");
            isValid = false;
        }
        
        if (getPassword().isEmpty()) {
            registValid.lblErrorPassword.setText("*debe contener 8-25 caracteres");
            isValid = false;
        } else if (getPassword().length() < 8 || getPassword().length() > 28) {
            registValid.lblErrorPassword.setText("*debe contener 8-25 caracteres");
            isValid = false;
        }
        
        return isValid;
    }
    
}
 