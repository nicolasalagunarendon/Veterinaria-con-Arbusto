package uniquindio.edu.co.poo.model.factories;

import uniquindio.edu.co.poo.model.Cliente;
import uniquindio.edu.co.poo.model.Mascota;

import java.time.LocalDate;

public class MascotaFactory implements AnimalFactory {
    private final String id;
    private final String nombre;
    private final String especie;
    private final String raza;
    private final LocalDate fechaNacimiento;
    private final float peso;
    private final Cliente propietario;

    public MascotaFactory(
            String id,
            String nombre,
            String especie,
            String raza,
            LocalDate fechaNacimiento,
            float peso,
            Cliente propietario
    ) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.fechaNacimiento = fechaNacimiento;
        this.peso = peso;
        this.propietario = propietario;
    }

    @Override
    public Mascota crearAnimal() {
        return new Mascota.MascotaBuilder()
                .id(id)
                .nombre(nombre)
                .especie(especie)
                .raza(raza)
                .fechaNacimiento(fechaNacimiento)
                .peso(peso)
                .propietario(propietario)
                .build();
    }
}

/*
AnimalFactory perroFactory = new PerroFactory("Firulais", 15.2f);
AnimalFactory gatoFactory = new GatoFactory("Michi", 4.8f);

Animal animal1 = perroFactory.crearAnimal();
Animal animal2 = gatoFactory.crearAnimal();

 */
