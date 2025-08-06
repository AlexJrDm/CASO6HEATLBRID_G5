package controller;
//ESTE PAQUETE - CLASE ASIGNA PARTE DEL MÓDULO CERO
/*
    Crear y editar cuentas de usuario
    Asignar roles y permisos
    Configurar parámetros operativos
    Actualizar políticas institucionales
    Visualizar logs y auditorías
    Generar alertas de fallas
    Cargar y editar contenidos
    Asignar categorías y segmentos
    Configurar conexiones con sistemas externos
    Monitorear estado de integraciones
    Configurar políticas de autenticación
    Detectar accesos inusuales
*/
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import model.ConexionMongoDB;
import model.UserLogin;
import model.UserRegister;
import view_m1.Login_View;
import ViewMain_m2.MainMenuClient_View;
import view_m1.RegisterJFrame;

public class GeneralController implements ActionListener {
    private ConexionMongoDB mongo;
    private UserLogin viewLoginModel;
    private UserRegister viewRegisterModel;
    private Login_View loginView;
    private RegisterJFrame registerView;
    private UserController userController;
    private MainMenuClient_View menu;

    public GeneralController(ConexionMongoDB mongo, UserLogin viewLoginModel, UserRegister viewRegisterModel, MainMenuClient_View menu) {
        this.mongo = ConexionMongoDB.getInstance();
        this.viewLoginModel = viewLoginModel;
        this.viewRegisterModel = viewRegisterModel;

        this.loginView = new Login_View();
        this.registerView = new RegisterJFrame();
        this.menu = new MainMenuClient_View();

        this.userController = new UserController(viewLoginModel, viewRegisterModel, this.mongo);

        // Asociar listeners a botones
        loginView.btnLogin.addActionListener(this);
        loginView.btnRegist.addActionListener(this);
        registerView.btnCreateAccount.addActionListener(this);
        registerView.txtBtnReturn.addActionListener(this);
    }
    
    public void starView() {
        loginView.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        // Botón de inicio de sesión
        if (e.getSource() == loginView.btnLogin) {
            String user = loginView.txtUserName.getText().trim();
            String password = new String(loginView.txtPassword.getPassword());

            viewLoginModel.setUser(user);
            viewLoginModel.setPassword(password);

            if (viewLoginModel.isValid(loginView)) {
                if (userController.login(user, password)) {
                    JOptionPane.showMessageDialog(null, "Inicio de sesión exitoso.");
                    //VENTANA PARA MENU PRINCIPAL
                    menu.setVisible(true);
                    loginView.setVisible(false);
                } else {
                    JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrectos.");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Error de inicio de sesion");
            }
        }

        // Botón para ir al registro
        else if (e.getSource() == loginView.btnRegist) {
            loginView.setVisible(false);
            registerView.setVisible(true);
        }

        // Botón de registro de nuevo usuario
        else if (e.getSource() == registerView.btnCreateAccount) {
            // Recolectar datos del formulario
            String names = registerView.txtNames.getText().trim();
            String lastNames = registerView.txtLastNames.getText().trim();
            String user = registerView.txtUser.getText().trim();
            String email = registerView.txtEmail.getText().trim();
            String emailAddress = (String) registerView.jComboBox1.getSelectedItem();
            String password = new String(registerView.txtPassword.getPassword());
            int age = Integer.parseInt(registerView.spAge.getValue().toString());

            // Setear en el modelo
            viewRegisterModel.setNames(names);
            viewRegisterModel.setLastNames(lastNames);
            viewRegisterModel.setUser(user);
            viewRegisterModel.setEmail(email);
            viewRegisterModel.setEmailAddress(emailAddress);
            viewRegisterModel.setPassword(password);
            viewRegisterModel.setAge(age);

            if (viewRegisterModel.isValid(registerView)) {
                String id = userController.registUser(viewRegisterModel);
                if (id != null) {
                    JOptionPane.showMessageDialog(null, "Registro exitoso. ID: " + id);
                    registerView.setVisible(false);
                    loginView.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "Error al registrar usuario.");
                }
            }
        }

        // Botón para volver al login
        else if (e.getSource() == registerView.txtBtnReturn) {
            registerView.setVisible(false);
            loginView.setVisible(true);
        }
    }
}
