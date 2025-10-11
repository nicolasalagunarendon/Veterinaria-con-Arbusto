package uniquindio.edu.co.poo.model.factories;

import uniquindio.edu.co.poo.model.Cliente;
import uniquindio.edu.co.poo.model.Usuario;

public class ClienteFactory implements UsuarioFactory {
    private String id;
    private String nombreCompleto;
    private String email;
    private String direccion;

    public ClienteFactory(String id, String nombreCompleto, String email, String direccion) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.email = email;
        this.direccion = direccion;
    }


    @Override
    public Usuario crearUsuario() {
        return new Cliente.ClienteBuilder()
                .id(id)
                .nombreCompleto(nombreCompleto)
                .email(email)
                .direccion(direccion)
                .build();
    }
}


