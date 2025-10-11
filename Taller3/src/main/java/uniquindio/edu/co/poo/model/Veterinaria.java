package uniquindio.edu.co.poo.model;

import java.util.ArrayList;

public class Veterinaria {
    private String nombre;
    private String nit;
    private String email;
    private String telefono;
    private String direccion;
    private ArrayList<Cliente> listaClientes;
    private ArrayList<Veterinario> listaVeterinarios;
    private ArrayList<Secretario> listaSecretarios;
    private ArrayList<Administrador> listaAdministradores;
    private ArrayList<Mascota> listaMascotas;
    private ArrayList<Cita> listaCitas;
    private ArrayList<Factura> listaFactura;

    private Veterinaria(){
        this.nombre= "Veterinaria Perreadora";
        this.nit= "1092098765";
        this.email= "veterinariaperreadora@gmail.com";
        this.telefono= "3112254350";
        this.direccion= "en la esquina, volteando a la derecha";
        this.listaClientes = new ArrayList<>();
        this.listaVeterinarios = new ArrayList<>();
        this.listaSecretarios = new ArrayList<>();
        this.listaAdministradores = new ArrayList<>();
        this.listaMascotas = new ArrayList<>();
        this.listaCitas = new ArrayList<>();
        this.listaFactura = new ArrayList<>();
    }

    private static /*final*/ Veterinaria vet= new Veterinaria();

    public synchronized static Veterinaria getInstance(){
        if(vet == null){
            vet= new Veterinaria();
        } return vet;
    }

    public String getNombre() {
        return nombre;}

    public void setNombre(String nombre) {
        this.nombre = nombre;}

    public String getNit() {
        return nit;}

    public void setNit(String nit) {
        this.nit = nit;}

    public String getEmail() {
        return email;}

    public void setEmail(String email) {
        this.email = email;}

    public String getTelefono() {
        return telefono;}

    public void setTelefono(String telefono) {
        this.telefono = telefono;}

    public String getDireccion() {
        return direccion;}

    public void setDireccion(String direccion) {
        this.direccion = direccion;}

    public ArrayList<Cliente> getListaClientes() {
        return listaClientes;}

    public void setListaClientes(ArrayList<Cliente> listaClientes) {
        this.listaClientes = listaClientes;}

    public ArrayList<Veterinario> getListaVeterinarios() {
        return listaVeterinarios;}

    public void setListaVeterinarios(ArrayList<Veterinario> listaVeterinarios) {
        this.listaVeterinarios = listaVeterinarios;}

    public ArrayList<Secretario> getListaSecretarios() {
        return listaSecretarios;}

    public void setListaSecretarios(ArrayList<Secretario> listaSecretarios) {
        this.listaSecretarios = listaSecretarios;}

    public ArrayList<Administrador> getListaAdministradores() {
        return listaAdministradores;}

    public void setListaAdministradores(ArrayList<Administrador> listaAdministradores) {
        this.listaAdministradores = listaAdministradores;}

    public ArrayList<Mascota> getListaMascotas() {
        return listaMascotas;}

    public void setListaMascotas(ArrayList<Mascota> listaMascotas) {
        this.listaMascotas = listaMascotas;}

    public ArrayList<Cita> getListaCitas() {
        return listaCitas;}

    public void setListaCitas(ArrayList<Cita> listaCitas) {
        this.listaCitas = listaCitas;}

    public ArrayList<Factura> getListaFactura() {
        return listaFactura;}

    public void setListaFactura(ArrayList<Factura> listaFactura) {
        this.listaFactura = listaFactura;}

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

    public void agregarSecretario(Secretario secretario){
        for(Secretario s: listaSecretarios){
            if(s.getId().equals(secretario.getId())){
                throw new IllegalArgumentException("[Secretario]Error: el secretario ya existe");
            }
        }listaSecretarios.add(secretario);
    }

    public void eliminarSecretario(Secretario secretario){
        for(Secretario s: listaSecretarios){
            if(s.getId().equals(secretario.getId())){
                listaSecretarios.remove(s);
                return;
            }
        }throw new IllegalArgumentException("[Secretario]Error: el secretario no existe");
    }

    public void agregarAdministrador(Administrador administrador){
        for(Administrador a : listaAdministradores){
            if(a.getId().equals(administrador.getId())){
                throw new IllegalArgumentException("[Administrador]Error: el administrador ya existe");
            }
        }listaAdministradores.add(administrador);
    }

    public void eliminarAdministrador(Administrador administrador){
        for(Administrador a : listaAdministradores){
            if(a.getId().equals(administrador.getId())){
                listaAdministradores.remove(a);
                return;
            }
        }throw new IllegalArgumentException("[Administrador]Error: el administrador no existe");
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

    public int getNumeroClientes(){
        return listaClientes.size();
    }

    public int getNumeroMascotas(){
        return listaMascotas.size();
    }

    public int getNumeroVeterinarios(){
        return listaVeterinarios.size();
    }

    public int getNumerosecretarios(){
        return listaSecretarios.size();
    }

    public int getNumeroAdministradores(){
        return listaAdministradores.size();
    }

    public int getNumeroCitas(){
        return listaCitas.size();
    }

    public int getNumeroFacturas(){
        return listaFactura.size();
    }



}
