package uniquindio.edu.co.poo.model;

public abstract class Usuario {
    protected String id;
    protected String nombreCompleto;
    protected String email;
    //protected String rol; //sujeto a cambios

    protected Usuario(String id, String nombreCompleto, String email) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.email = email;
    }

    public abstract String getTipo();

    public String getId() { return id; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getEmail() { return email; }
    public void setId(String id) { this.id = id; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
    public void setEmail(String email) { this.email = email; }



}
