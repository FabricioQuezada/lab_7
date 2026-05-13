import java.util.Scanner;


    public static void main(String[] args) {
        RegistroSismos registro = new RegistroSismos();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Registro de sismos");

        System.out.println(" Datos correctos ");
        try {
            registro.agregarSismo(6.5f, "Región de Valparaíso", "La Ligua");
            registro.agregarSismo(4.2f, "Región Metropolitana", "Santiago");
            registro.agregarSismo(7.1f, "Región del Biobío", "Concepción");
        } catch (SismoInvalidoException e) {
            System.out.println("Error: " + e.getMessage());
        }

        registro.mostrarSismos();

        System.out.print("¿Desea ingresar un sismo manualmente? (s/n): ");
        String respuesta = scanner.nextLine();

        if (respuesta.equalsIgnoreCase("s")) {
            try {
                System.out.print("Ingrese magnitud (usar coma): ");

                float mag = scanner.nextFloat();
                scanner.nextLine();

                System.out.print("Ingrese región: ");
                String reg = scanner.nextLine();

                System.out.print("Ingrese epicentro: ");
                String epi = scanner.nextLine();

                registro.agregarSismo(mag, reg, epi);
                registro.mostrarSismos();

            } catch (SismoInvalidoException e) {
                System.out.println("ERROR DETECTADO: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error de formato: " + e.getMessage());
            }
        }

        scanner.close();
        System.out.println("Programa finalizado.");
    }
