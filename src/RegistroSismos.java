import java.util.ArrayList;

public class RegistroSismos {
    private ArrayList<Sismo> sismos;

    public RegistroSismos() {
        sismos = new ArrayList<>();
    }

    public void agregarSismo(float magnitud, String region, String epicentro)
            throws SismoInvalidoException {


        if (Float.isNaN(magnitud)) {
            throw new SismoInvalidoException("Error: La magnitud no es un número válido.");
        }


        if (magnitud < 0 || magnitud > 10) {
            throw new SismoInvalidoException("Error: La magnitud debe estar entre 0 y 10.");
        }


        if (region == null || region.trim().isEmpty()) {
            throw new SismoInvalidoException("Error: La región debe ser un String válido no vacío.");
        }


        if (epicentro == null || epicentro.trim().isEmpty()) {
            throw new SismoInvalidoException("Error: El epicentro debe ser un String válido no vacío.");
        }

        Sismo nuevoSismo = new Sismo(magnitud, region, epicentro);
        sismos.add(nuevoSismo);
        System.out.println("Sismo agregado correctamente.");
    }

    public void mostrarSismos() {
        if (sismos.isEmpty()) {
            System.out.print("No hay sismos registrados.");
            return;
        }

        System.out.println("\n=== LISTA DE SISMOS ===");
        for (int i = 0; i < sismos.size(); i++) {
            System.out.println((i + 1) + ". " + sismos.get(i));
        }
    }
}
