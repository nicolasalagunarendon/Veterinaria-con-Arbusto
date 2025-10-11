package uniquindio.edu.co.poo.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Objects;

public class Mascota {
    private String ID;
    private String nombre;
    private String especie;
    private String raza;
    private LocalDate fechaNacimiento;
    private float peso;
    private Cliente propietario;
    private ArrayList<Cita> historial;

    public Mascota(MascotaBuilder builder) {
        this.ID = builder.ID;
        this.nombre = builder.nombre;
        this.especie = builder.especie;
        this.raza = builder.raza;
        this.fechaNacimiento = builder.fechaNacimiento;
        this.peso = builder.peso;
        this.propietario = builder.propietario;
        this.historial = new ArrayList<>();
    }

    public static class MascotaBuilder {
        private String ID;
        private String nombre;
        private String especie;
        private String raza;
        private LocalDate fechaNacimiento;
        private float peso;
        private Cliente propietario;
        private ArrayList<Cita> historial;

        public MascotaBuilder id(String id) {
            this.ID = id;
            return this;}

        public MascotaBuilder nombre(String nombre) {
            this.nombre = nombre;
            return this;}

        public MascotaBuilder especie(String especie) {
            this.especie = especie;
            return this;}

        public MascotaBuilder raza(String raza) {
            this.raza = raza;
            return this;}

        public MascotaBuilder fechaNacimiento(LocalDate fechaNacimiento) {
            this.fechaNacimiento = fechaNacimiento;
            return this;}

        public MascotaBuilder peso(float peso) {
            this.peso = peso;
            return this;}

        public MascotaBuilder propietario(Cliente propietario) {
            this.propietario = propietario;
            return this;}

        public Mascota build() {
            return new Mascota(this);
        }
    }

    public String getID() {
        return ID;}

    public void setID(String ID) {
        this.ID = ID;}

    public String getNombre() {
        return nombre;}

    public void setNombre(String nombre) {
        this.nombre = nombre;}

    public String getEspecie() {
        return especie;}

    public void setEspecie(String especie) {
        this.especie = especie;}

    public String getRaza() {
        return raza;}

    public void setRaza(String raza) {
        this.raza = raza;}

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;}

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;}

    public float getPeso() {
        return peso;}

    public void setPeso(float peso) {
        this.peso = peso;}

    public Cliente getPropietario() {
        return propietario;}

    public void setPropietario(Cliente propietario) {
        this.propietario = propietario;}

    public ArrayList<Cita> getHistorial() {
        return historial;}

    public void setHistorial(ArrayList<Cita> historial) {
        this.historial = historial;}

    public void agregarCita(Cita cita){
        for(Cita c:historial){
            if(c.equals(cita)){
                throw new IllegalArgumentException("[Mascota]Error: la cita ya existe");
            }
        } historial.add(cita);
    }

    public void eliminarCita(Cita cita){
        for(Cita c:historial){
            if(c.equals(cita)){
                historial.remove(c);
                return;
            }
        }throw new IllegalArgumentException("[Mascota]Error: la cita no existe");
    }

    public String getInfo(){
        return "ID: " + ID + "\nNombre: " + nombre + "\nEspecie: " + especie + "\nRaza: " + raza +
                "\nFecha de Nacimiento: " + fechaNacimiento + "\nPeso: " + peso + "\nPropietario: "  + propietario
                + "\n";
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Mascota m = (Mascota) o;
        return Objects.equals(ID, m.getID()) &&
                Objects.equals(nombre, m.getNombre()) &&
                Objects.equals(especie, m.getEspecie()) &&
                Objects.equals(raza, m.getRaza()) &&
                Objects.equals(fechaNacimiento, m.getFechaNacimiento()) &&
                Objects.equals(peso, m.getPeso()) &&
                Objects.equals(propietario, m.getPropietario());
    }

    @Override
    public int hashCode(){
        return Objects.hash(ID, nombre, raza, peso, fechaNacimiento, propietario);
    }
}
