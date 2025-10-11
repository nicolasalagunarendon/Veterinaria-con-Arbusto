package uniquindio.edu.co.poo.model;

import java.util.ArrayList;
import java.util.List;

public class Veterinario extends Usuario {
    private String nLicencia;
    private List<String> listaConsultorios;

    public Veterinario(VeterinarioBuilder builder) {
        super(builder.id, builder.nombreCompleto, builder.email); // Constructor de Usuario
        this.nLicencia = builder.nLicencia;
        this.listaConsultorios =new ArrayList<>();
    }

    public static class VeterinarioBuilder {
        private String id;
        private String nombreCompleto;
        private String email;
        private String nLicencia;

        public VeterinarioBuilder id(String id) {
            this.id = id;
            return this;}

        public VeterinarioBuilder nombreCompleto(String nombreCompleto) {
            this.nombreCompleto = nombreCompleto;
            return this;}

        public VeterinarioBuilder email(String email) {
            this.email = email;
            return this;}

        public VeterinarioBuilder nLicencia(String nLicencia) {
            this.nLicencia = nLicencia;
            return this;}

        public Veterinario build() {
            return new Veterinario(this);
        }
    }

    public String getnLicencia() {
        return nLicencia;}

    public void setnLicencia(String nLicencia) {
        this.nLicencia = nLicencia;}

    public List<String> getListaConsultorios() {
        return listaConsultorios;}

    public void setListaConsultorios(List<String> listaConsultorios) {
        this.listaConsultorios = listaConsultorios;}

    public void agregarConsultorio(String consultorio) {
        for(int i=0;i<listaConsultorios.size();i++){
            if(consultorio.equals(listaConsultorios.get(i))){
                throw new IllegalArgumentException("[Veterinario]Error: La consulta ya existe");
            }
        }listaConsultorios.add(consultorio);
    }

    public void eliminarConsultorio(String consultorio) {
        for(int i=0;i<listaConsultorios.size();i++){
            if(consultorio.equals(listaConsultorios.get(i))){
                listaConsultorios.remove(i);
                return;
            }
        }throw new IllegalArgumentException("[Veterinario]Error: La consulta no existe");
    }

    @Override
    public String getTipo(){
        return "Veterinario";
    }

    public String getInfo(){
        return "ID: " + id + "\nNombre: " + nombreCompleto + "\nEmail: " + email + "\nLicencia: " +  nLicencia + "\n";
    }
}
