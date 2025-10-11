package uniquindio.edu.co.poo.model;

import java.util.Objects;

public class Administrador extends Usuario{
    private Veterinaria veterinaria;

    public Administrador(AdministradorBuilder builder){
        super(builder.id, builder.nombreCompleto, builder.email);
        this.veterinaria= Veterinaria.getInstance();
    }

    public static class AdministradorBuilder{
        private String id;
        private String nombreCompleto;
        private String email;

        public AdministradorBuilder id(String id) {
            this.id = id;
            return this;}

        public AdministradorBuilder nombreCompleto(String nombreCompleto) {
            this.nombreCompleto = nombreCompleto;
            return this;}

        public AdministradorBuilder email(String email) {
            this.email = email;
            return this;}

        public Administrador build(){
            return new Administrador(this);
        }
    }

    public String getInfo(){
        return "ID: " + id + "\nNombre: " + nombreCompleto + "\nEmail: " + email + "\n";
    }

    @Override
    public String getTipo() {
        return "Administrador";
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Administrador ad = (Administrador) o;
        return  Objects.equals(id, ad.getId()) &&
                Objects.equals(nombreCompleto, ad.nombreCompleto) &&
                Objects.equals(email, ad.email);
    }
}
