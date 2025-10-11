package uniquindio.edu.co.poo.model;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public class Cita {
    private String id;
    private TipoServicio tipoServicio;
    private Cliente cliente;
    private Mascota mascota;
    private Veterinario veterinario;
    private LocalDate fecha;
    private String consultorio;
    private EstadoCita estadoCita;
    private String observaciones;

    public Cita(CitaBuilder citaBuilder) {
        this.id = UUID.randomUUID().toString();  //vea bo
        this.tipoServicio = citaBuilder.tipoServicio;
        this.cliente = citaBuilder.cliente;
        this.mascota = citaBuilder.mascota;
        this.veterinario = citaBuilder.veterinario;
        this.fecha = LocalDate.now();
        this.consultorio = citaBuilder.consultorio ;
        this.estadoCita = citaBuilder.estadoCita;
        this.observaciones = citaBuilder.observaciones;
    }


    public static class CitaBuilder {
        private String id;
        private TipoServicio tipoServicio;
        private Cliente cliente;
        private Mascota mascota;
        private Veterinario veterinario;
        private LocalDate fecha;
        private String consultorio;
        private EstadoCita estadoCita;
        public String observaciones;


        public CitaBuilder tipoServicio(byte valor) {
            this.tipoServicio = TipoServicio.getTipoServicio(valor);
            return this;}

        public CitaBuilder cliente(Cliente cliente) {
            this.cliente = cliente;
            return this;}

        public CitaBuilder mascota(Mascota mascota) {
            this.mascota = mascota;
            return this;}

        public CitaBuilder veterinario(Veterinario veterinario) {
            this.veterinario = veterinario;
            return this;}

        public CitaBuilder consultorio(String consultorio) {
            this.consultorio = consultorio;
            return this;}

        public CitaBuilder estadoCita(byte valor) {
            this.estadoCita = EstadoCita.getEstadoCita(valor);
            return this;}

        public CitaBuilder observaciones(String observaciones) {
            this.observaciones = observaciones;
            return this;}

        public Cita  build() {
            return new Cita(this);
        }
    }

    public String getInfo(){
        return "ID: " + id + "\nTipo de Servicio: " + tipoServicio + "\nCliente: " + cliente + "\nMascota: " + mascota +
                "\nVererinario: " + veterinario + "\nFecha: " + fecha +  "\nConsultorio: " + consultorio +
                "\nEstado de la cita: " + estadoCita + "\nObservaciones: " + observaciones;
    }

    public String getId() {
        return id;}

    public void setId(String id) {
        this.id = id;}

    public TipoServicio getTipoServicio() {
        return tipoServicio;}

    public void setTipoServicio(TipoServicio tipoServicio) {
        this.tipoServicio = tipoServicio;}

    public Cliente getCliente() {
        return cliente;}

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;}

    public Mascota getMascota() {
        return mascota;}

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;}

    public Veterinario getVeterinario() {
        return veterinario;}

    public void setVeterinario(Veterinario veterinario) {
        this.veterinario = veterinario;}

    public LocalDate getFecha() {
        return fecha;}

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;}

    public String getConsultorio() {
        return consultorio;}

    public void setConsultorio(String consultorio) {
        this.consultorio = consultorio;}

    public EstadoCita getEstadoCita() {
        return estadoCita;}

    public void setEstadoCita(EstadoCita estadoCita) {
        this.estadoCita = estadoCita;}

    public String getObservaciones() {
        return observaciones;}

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;}

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Cita cita = (Cita) obj;
        return Objects.equals(tipoServicio, cita.tipoServicio) &&
                Objects.equals(cliente, cita.cliente) &&
                Objects.equals(mascota, cita.mascota) &&
                Objects.equals(veterinario, cita.veterinario) &&
                Objects.equals(fecha, cita.fecha) &&
                Objects.equals(consultorio, cita.consultorio) &&
                Objects.equals(estadoCita, cita.estadoCita);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tipoServicio, cliente, mascota, veterinario, fecha, consultorio);
    }

}
