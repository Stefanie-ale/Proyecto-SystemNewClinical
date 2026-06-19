package LOGS;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {

    private static final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static Logger getInstance() {
      
        throw new UnsupportedOperationException("Unimplemented method 'getInstance'");
    }

    public void log(String message) {
       
        throw new UnsupportedOperationException("Unimplemented method 'log'");
    }
     public static void info(String clase, String mensaje) {
        String timestamp = dtf.format(LocalDateTime.now());
        // Formato: [FECHA] [NIVEL] [CLASE] - MENSAJE
        System.out.println(String.format("[%s] [INFO] [%s] - %s", timestamp, clase, mensaje));
    }
}

