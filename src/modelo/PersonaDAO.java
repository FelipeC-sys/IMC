package modelo;

import java.util.ArrayList;

public class PersonaDAO {

    private ArrayList<PersonaDTO> lista = new ArrayList<>();

    public void registrar(PersonaDTO p) {
        lista.add(p);
    }

    public PersonaDTO consultar(int index) {
        if (index >= 0 && index < lista.size()) {
            return lista.get(index);
        }
        return null;
    }

    public ArrayList<PersonaDTO> getLista() {
        return lista;
    }
}