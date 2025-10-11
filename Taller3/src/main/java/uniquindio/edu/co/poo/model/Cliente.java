package uniquindio.edu.co.poo.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Cliente extends Usuario {
    private String direccion;
    private List<Cita> historialCitas;
    private List<Factura> listasFacturas;

    public Cliente(ClienteBuilder builder) {
        super(builder.id, builder.nombreCompleto, builder.email);
        this.direccion = builder.direccion;
        this.historialCitas = new ArrayList<>();
        this.listasFacturas = new ArrayList<>();
    }

    public static class ClienteBuilder {
        private String id;
        private String nombreCompleto;
        private String email;
        private String direccion;

        public ClienteBuilder id(String id) {
            this.id = id;
            return this;}

        public ClienteBuilder nombreCompleto(String nombreCompleto) {
            this.nombreCompleto = nombreCompleto;
            return this;}

        public ClienteBuilder email(String email) {
            this.email = email;
            return this;}

        public ClienteBuilder direccion(String direccion) {
            this.direccion = direccion;
            return this;}

        public Cliente build() {
            return new Cliente(this);
        }
    }

    public String getDireccion() {
        return direccion;}

    public void setDireccion(String direccion) {
        this.direccion = direccion;}

    public List<Cita> getHistorialCitas() {
        return historialCitas;}

    public void setHistorialCitas(List<Cita> historialCitas) {
        this.historialCitas = historialCitas;}

    public List<Factura> getListasFacturas() {
        return listasFacturas;}

    public void setListasFacturas(List<Factura> listasFacturas) {
        this.listasFacturas = listasFacturas;}

    public void agregarCita(Cita cita) {
        for(Cita c : this.historialCitas) {
            if(c.getId().equals(cita.getId())) {
                throw new IllegalArgumentException("[Cliente]Error: la cita ya existe");
            }
        } historialCitas.add(cita);
    }

    public void eliminarCita(Cita cita) {
        for(Cita c : this.historialCitas) {
            if(c.getId().equals(cita.getId())) {
                historialCitas.remove(c);
                return;
            }
        }throw new IllegalArgumentException("[Cliente]Error: la cita no existe");
    }

    public void agregarListaFacturas(Factura factura) {
        for(Factura f : this.listasFacturas) {
            if(f.getId().equals(factura.getId())) {
                throw new IllegalArgumentException("[Cliente]Error: la  factura ya existe");
            }
        } listasFacturas.add(factura);
    }

    public void eliminarListaFacturas(Factura factura) {
        for(Factura f : this.listasFacturas) {
            if(f.getId().equals(factura.getId())) {
                listasFacturas.remove(f);
                return;
            }
        }throw new IllegalArgumentException("[Cliente]Error: la  factura no existe");
    }

    @Override
    public String getTipo(){
        return "Cliente";
    }

    public String getInfo(){
        return "ID: " + id + "\nNombre: " + nombreCompleto + "\nEmail: " + email +  "\nDireccion: " + direccion + "\n";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cliente c = (Cliente) o;
        return Objects.equals(id, c.getId()) &&
                Objects.equals(nombreCompleto, c.getNombreCompleto()) &&
                Objects.equals(email, c.getEmail()) &&
                Objects.equals(direccion ,c.getDireccion());
    }

    @Override
    public int hashCode() {
        return Objects.hash(id,nombreCompleto,email,direccion);
    }


}
