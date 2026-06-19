package LOGS;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {

    // La instancia única de Logger
    private static Logger instancia;

    private static final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // Constructor privado para evitar que creen copias fuera de la clase
    private Logger() {}

    public static Logger getInstance() {
        if (instancia == null) {
            instancia = new Logger();
        }
        return instancia;
    }

    public void log(String message) {
        String timestamp = dtf.format(LocalDateTime.now());
        System.out.println(String.format("[%s] [LOG] - %s", timestamp, message));
    }

    public static void info(String clase, String mensaje) {
        String timestamp = dtf.format(LocalDateTime.now());
        // Formato: [FECHA] [NIVEL] [CLASE] - MENSAJE
        System.out.println(String.format("[%s] [INFO] [%s] - %s", timestamp, clase, mensaje));
    }
}

