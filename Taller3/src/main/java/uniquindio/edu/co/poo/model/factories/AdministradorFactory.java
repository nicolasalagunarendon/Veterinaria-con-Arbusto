package uniquindio.edu.co.poo.model.factories;

import uniquindio.edu.co.poo.model.Administrador;
import uniquindio.edu.co.poo.model.Usuario;

public class AdministradorFactory implements UsuarioFactory {
    private final String id;
    private final String nombreCompleto;
    private final String email;

    public AdministradorFactory(
            String id,
            String nombreCompleto,
            String email
    ) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.email = email;
    }

    @Override
    public Usuario crearUsuario() {
        return new Administrador.AdministradorBuilder()
                .id(id)
                .nombreCompleto(nombreCompleto)
                .email(email)
                .build();
    }
}
