
import GUI.Login_Inicio;
import CONTROLADOR.SystemController;
import javax.swing.SwingUtilities;

public class AppReal {
    public static void main(String[] args) {
        SystemController controlador = new SystemController();


        // 2. Lanzamos la ventana principal usando SwingUtilities 
        // (es una buena práctica en Java para evitar errores visuales)
        SwingUtilities.invokeLater(() -> {
          Login_Inicio login = new Login_Inicio(controlador);
          login.setVisible(true);
        });
    }
}

