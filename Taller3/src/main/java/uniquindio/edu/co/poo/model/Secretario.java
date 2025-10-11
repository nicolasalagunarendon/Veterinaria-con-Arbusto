package uniquindio.edu.co.poo.model;

import java.util.ArrayList;

public class Secretario extends Usuario{
    private String password;
    private ArrayList<Cliente> listaClientes;
    private ArrayList<Veterinario> listaVeterinarios;
    private ArrayList<Mascota> listaMascotas;
    private ArrayList<Cita> listaCitas;
    private ArrayList<Factura> listaFactura;

    public Secretario(SecretarioBuilder builder) {
        super(builder.id, builder.nombreCompleto, builder.email);
        this.password = builder.password;
        this.listaClientes = Veterinaria.getInstance().getListaClientes();
        this.listaVeterinarios = Veterinaria.getInstance().getListaVeterinarios();
        this.listaMascotas = Veterinaria.getInstance().getListaMascotas();
        this.listaCitas = Veterinaria.getInstance().getListaCitas();
        this.listaFactura = Veterinaria.getInstance().getListaFactura();
    }

    public static class SecretarioBuilder {
        private String id;
        private String nombreCompleto;
        private String email;
        private String password;


        public SecretarioBuilder id(String id) {
            this.id = id;
            return this;}

        public SecretarioBuilder nombreCompleto(String nombreCompleto) {
            this.nombreCompleto = nombreCompleto;
            return this;}

        public SecretarioBuilder email(String email) {
            this.email = email;
            return this;}

        public SecretarioBuilder password(String password) {
            this.password = password;
            return this;}

        public Secretario build(){
            return new Secretario(this);
        }
    }

    public String getPassword() {
        return password;}

    public void setPassword(String password) {
        this.password = password;}

    public void agregarCliente(Cliente cliente){
        for(Cliente c : listaClientes){
            if(c.getId().equals(cliente.getId())){
                throw new IllegalArgumentException("[Secretario]Error: el cliente ya existe");
            }
        }listaClientes.add(cliente);
    }

    public void eliminarCliente(Cliente cliente){
        for(Cliente c : listaClientes){
            if(c.getId().equals(cliente.getId())){
                listaClientes.remove(c);
                return;
            }
        }throw new IllegalArgumentException("[Secretario]Error: el cliente no existe");
    }

    public void agregarVeterinario(Veterinario veterinario){
        for(Veterinario v : listaVeterinarios){
            if(v.getId().equals(veterinario.getId())){
                throw new IllegalArgumentException("[Secretario]Error: el veterinario ya existe");
            }
        }listaVeterinarios.add(veterinario);
    }

    public void eliminarVeterinario(Veterinario veterinario){
        for(Veterinario v : listaVeterinarios){
            if(v.getId().equals(veterinario.getId())){
                listaVeterinarios.remove(v);
                return;
            }
        }throw new IllegalArgumentException("[Secretario]Error: el veterinario no existe");
    }

    public void agregarMascota(Mascota mascota){
        for(Mascota m : listaMascotas){
            if(m.getID().equals(mascota.getID())){
                throw new IllegalArgumentException("[Secretario]Error: la mascota ya existe");
            }
        }listaMascotas.add(mascota);
    }

    public void eliminarMascota(Mascota mascota){
        for(Mascota m : listaMascotas){
            if(m.getID().equals(mascota.getID())){
                listaMascotas.remove(m);
                return;
            }
        }throw new IllegalArgumentException("[Secretario]Error: la mascota no existe");
    }

    public void agregarCita(Cita cita){
        for(Cita c : listaCitas){
            if(c.getId().equals(cita.getId())){
                throw new IllegalArgumentException("[Secretario]Error: la cita ya existe");
            }
        }listaCitas.add(cita);
    }

    public void eliminarCita(Cita cita){
        for(Cita c : listaCitas){
            if(c.getId().equals(cita.getId())){
                listaCitas.remove(c);
                return;
            }
        }throw new IllegalArgumentException("[Secretario]Error: la cita no existe");
    }

    public void agregarFactura(Factura factura){
        for(Factura f : listaFactura){
            if(f.getId().equals(factura.getId())){
                throw new IllegalArgumentException("[Secretario]Error: la factura ya existe");
            }
        }listaFactura.add(factura);
    }

    public void eliminarFactura(Factura factura){
        for(Factura f : listaFactura){
            if(f.getId().equals(factura.getId())){
                listaFactura.remove(f);
                return;
            }
        }throw new IllegalArgumentException("[Secretario]Error: la factura no existe");
    }

    @Override
    public String getTipo() { return "Secretario"; }

    public String getInfo(){
        return "ID: " + id + "\nNombre: " + nombreCompleto + "\nEmail: " + email + "\nContraseña: " + password + "\n";
    }

}
