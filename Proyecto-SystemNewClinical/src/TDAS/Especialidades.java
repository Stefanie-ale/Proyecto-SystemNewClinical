package TDAS;
import java.util.HashMap;
import java.util.Map;

public class Especialidades { 

   
    private static final Map<String, String> ESPECIALIDADES_MAP = new HashMap<>();

    static {
        ESPECIALIDADES_MAP.put("pecho", "Cardiologia");
        ESPECIALIDADES_MAP.put("corazon", "Cardiologia");
        ESPECIALIDADES_MAP.put("hueso", "Traumatologia");
        ESPECIALIDADES_MAP.put("fractura", "Traumatologia");
        ESPECIALIDADES_MAP.put("cabeza", "Neurologia" );
        }

   
    public String determinarEspecialidad(String sintoma) {
        String sintomaLower = sintoma.toLowerCase();
        
        for (Map.Entry<String, String> entry : ESPECIALIDADES_MAP.entrySet()) {
            if (sintomaLower.contains(entry.getKey())) {
                return entry.getValue();
            }
        }
        return "Medicina General"; 
    }
}
