package uniquindio.edu.co.poo.app;

import uniquindio.edu.co.poo.model.Cliente;
import uniquindio.edu.co.poo.model.*;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Veterinaria db = Veterinaria.getInstance();

    public static void main(String[] args) {
        quemarDatosIniciales();
        System.out.println("Bienvenido al sistema de la veterinaria");

        while (true) {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Ver cantidad de clientes");
            System.out.println("2. Mostrar lista de objetos");
            System.out.println("3. Añadir objeto");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                int opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 0:
                        System.out.println("Saliendo... ¡Hasta luego!");
                        return;

                    case 1:
                        System.out.println("Cantidad de clientes: " + db.getListaClientes().size());
                        break;

                    case 2:
                        mostrarListas();
                        break;

                    case 3:
                        anadirObjeto();
                        break;

                    default:
                        throw new IllegalArgumentException("Opción inválida: " + opcion);
                }
            } catch (NumberFormatException ex) {
                System.out.println("Debe ingresar un número válido.");
            } catch (IllegalArgumentException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    private static void quemarDatosIniciales() {
        // Clientes
        Cliente c1 = new Cliente.ClienteBuilder()
                .id("C1")
                .nombreCompleto("Juan Pérez")
                .email("juan.perez@mail.com")
                .direccion("Calle Falsa 123")
                .build();
        Cliente c2 = new Cliente.ClienteBuilder()
                .id("C2")
                .nombreCompleto("Ana Gómez")
                .email("ana.gomez@mail.com")
                .direccion("Av. Siempre Viva 742")
                .build();
        db.getListaClientes().addAll(Arrays.asList(c1, c2));

        // Mascotas
        Mascota m1 = new Mascota.MascotaBuilder()
                .id("M1")
                .nombre("Firulais")
                .especie("Canino")
                .raza("Labrador")
                .fechaNacimiento(LocalDate.of(2018, 5, 20))
                .peso(22.5f)
                .propietario(c1)
                .build();
        Mascota m2 = new Mascota.MascotaBuilder()
                .id("M2")
                .nombre("Misi")
                .especie("Felino")
                .raza("Siames")
                .fechaNacimiento(LocalDate.of(2020, 8, 1))
                .peso(4.8f)
                .propietario(c2)
                .build();
        db.getListaMascotas().addAll(Arrays.asList(m1, m2));

        // Veterinarios
        Veterinario v1 = new Veterinario.VeterinarioBuilder()
                .id("V1")
                .nombreCompleto("Dra. Camila Ríos")
                .email("camila.rios@mail.com")
                .nLicencia("VET-001")
                .build();
        db.getListaVeterinarios().add(v1);

        // Secretario
        Secretario s1 = new Secretario.SecretarioBuilder()
                .id("S1")
                .nombreCompleto("Mario López")
                .email("mario.lopez@mail.com")
                .password("s3cr3t")
                .build();
        db.getListaSecretarios().add(s1);

        // Administrador
        Administrador a1 = new Administrador.AdministradorBuilder()
                .id("A1")
                .nombreCompleto("Laura Martínez")
                .email("laura.martinez@mail.com")
                .build();
        db.getListaAdministradores().add(a1);
    }

    private static void mostrarListas() {
        System.out.println("\n-- ¿Qué lista desea ver? --");
        System.out.println("1. Clientes");
        System.out.println("2. Mascotas");
        System.out.println("3. Veterinarios");
        System.out.println("4. Secretarios");
        System.out.println("5. Administradores\n");
        System.out.print("Seleccione una opción: ");

        try {
            int subOpcion = Integer.parseInt(scanner.nextLine());
            switch (subOpcion) {
                case 1:
                    db.getListaClientes().forEach(c -> System.out.println(c.getInfo()));
                    break;
                case 2:
                    db.getListaMascotas().forEach(m -> System.out.println(m.getInfo()));
                    break;
                case 3:
                    db.getListaVeterinarios().forEach(v -> System.out.println(v.getInfo()));
                    break;
                case 4:
                    db.getListaSecretarios().forEach(s -> System.out.println(s.getInfo()));
                    break;
                case 5:
                    db.getListaAdministradores().forEach(a -> System.out.println(a.getInfo()));
                    break;
                default:
                    throw new IllegalArgumentException("Opción de lista inválida: " + subOpcion);
            }
        } catch (NumberFormatException ex) {
            System.out.println("Debe ingresar un número válido.");
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private static void anadirObjeto() {
        System.out.println("\n-- ¿Qué tipo de objeto desea añadir? --");
        System.out.println("1. Cliente");
        System.out.println("2. Mascota");
        System.out.println("3. Veterinario");
        System.out.println("4. Secretario");
        System.out.println("5. Administrador");
        System.out.print("Seleccione una opción: ");

        try {
            int tipo = Integer.parseInt(scanner.nextLine());
            switch (tipo) {
                case 1:
                    System.out.print("ID: ");
                    String idC = scanner.nextLine();
                    System.out.print("Nombre completo: ");
                    String nameC = scanner.nextLine();
                    System.out.print("Email: ");
                    String emailC = scanner.nextLine();
                    System.out.print("Dirección: ");
                    String dir = scanner.nextLine();
                    Cliente nuevoC = new Cliente.ClienteBuilder()
                            .id(idC)
                            .nombreCompleto(nameC)
                            .email(emailC)
                            .direccion(dir)
                            .build();
                    db.getListaClientes().add(nuevoC);
                    System.out.println("Cliente añadido.");
                    break;

                case 2:
                    System.out.print("ID: ");
                    String idM = scanner.nextLine();
                    System.out.print("Nombre: ");
                    String nomM = scanner.nextLine();
                    System.out.print("Especie: ");
                    String esp = scanner.nextLine();
                    System.out.print("Raza: ");
                    String raz = scanner.nextLine();
                    System.out.print("Fecha de nacimiento (YYYY-MM-DD): ");
                    LocalDate fecha;
                    try {
                        fecha = LocalDate.parse(scanner.nextLine());
                    } catch (DateTimeParseException ex) {
                        System.out.println("Formato de fecha inválido.");
                        return;
                    }
                    System.out.print("Peso: ");
                    float peso = Float.parseFloat(scanner.nextLine());
                    System.out.print("ID de propietario existente: ");
                    String ownerId = scanner.nextLine();
                    Cliente prop = db.getListaClientes().stream()
                            .filter(c -> c.getId().equals(ownerId))
                            .findFirst()
                            .orElseThrow(() -> new IllegalArgumentException("Propietario no encontrado"));
                    Mascota nuevaM = new Mascota.MascotaBuilder()
                            .id(idM)
                            .nombre(nomM)
                            .especie(esp)
                            .raza(raz)
                            .fechaNacimiento(fecha)
                            .peso(peso)
                            .propietario(prop)
                            .build();
                    db.getListaMascotas().add(nuevaM);
                    System.out.println("Mascota añadida.");
                    break;

                case 3:
                    System.out.print("ID: ");
                    String idV = scanner.nextLine();
                    System.out.print("Nombre completo: ");
                    String nameV = scanner.nextLine();
                    System.out.print("Email: ");
                    String emailV = scanner.nextLine();
                    System.out.print("Número de licencia: ");
                    String lic = scanner.nextLine();
                    System.out.print("Consultorios (separados por coma): ");
                    List<String> consultorios = Arrays.stream(scanner.nextLine().split(","))
                            .map(String::trim)
                            .collect(Collectors.toList());
                    Veterinario nuevoV = new Veterinario.VeterinarioBuilder()
                            .id(idV)
                            .nombreCompleto(nameV)
                            .email(emailV)
                            .nLicencia(lic)
                            .build();
                    db.getListaVeterinarios().add(nuevoV);
                    System.out.println("Veterinario añadido.");
                    break;

                case 4:
                    System.out.print("ID: ");
                    String idS = scanner.nextLine();
                    System.out.print("Nombre completo: ");
                    String nameS = scanner.nextLine();
                    System.out.print("Email: ");
                    String emailS = scanner.nextLine();
                    System.out.print("Password: ");
                    String pwd = scanner.nextLine();
                    Secretario nuevoS = new Secretario.SecretarioBuilder()
                            .id(idS)
                            .nombreCompleto(nameS)
                            .email(emailS)
                            .password(pwd)
                            .build();
                    db.getListaSecretarios().add(nuevoS);
                    System.out.println("Secretario añadido.");
                    break;

                case 5:
                    System.out.print("ID: ");
                    String idA = scanner.nextLine();
                    System.out.print("Nombre completo: ");
                    String nameA = scanner.nextLine();
                    System.out.print("Email: ");
                    String emailA = scanner.nextLine();
                    Administrador nuevoA = new Administrador.AdministradorBuilder()
                            .id(idA)
                            .nombreCompleto(nameA)
                            .email(emailA)
                            .build();
                    db.getListaAdministradores().add(nuevoA);
                    System.out.println("Administrador añadido.");
                    break;

                default:
                    throw new IllegalArgumentException("Tipo de objeto inválido: " + tipo);
            }
        } catch (NumberFormatException ex) {
            System.out.println("Debe ingresar un número válido.");
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }
    }
}