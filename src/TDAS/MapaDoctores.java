package TDAS;
import java.util.*;
import MODEL.Doctor;

public class MapaDoctores {

    private HashMap<String, List<Doctor>> mapa;

    public MapaDoctores() {
        mapa = new HashMap<>();
    }
    // metodo para agregar un doctor al mapa
    public void agregar(Doctor doctor) {
        String especialidad = doctor.getEspecialidad(); 
        mapa.computeIfAbsent(especialidad, k -> new ArrayList<>()).add(doctor);
       
    }
    public List<Doctor> buscarPorEspecialidad(String especialidad) {
        return mapa.getOrDefault(especialidad, new ArrayList<>());
    }
// metodo para obtener todos los doctores disponibles 
    public List<Doctor> getDoctoresDisponibles() {
        List<Doctor> disponibles = new ArrayList<>();
        for (List<Doctor> lista : mapa.values())
            disponibles.addAll(lista);
        return disponibles;
    }
}

