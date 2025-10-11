package uniquindio.edu.co.poo.model.factories;

import uniquindio.edu.co.poo.model.Secretario;
import uniquindio.edu.co.poo.model.Usuario;

public class SecretarioFactory implements UsuarioFactory {
    private final String id;
    private final String nombreCompleto;
    private final String email;
    private final String password;

    public SecretarioFactory(String id, String nombreCompleto, String email, String password) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.email = email;
        this.password = password;
    }

    @Override
    public Usuario crearUsuario() {
        return new Secretario.SecretarioBuilder()
                .id(id)
                .nombreCompleto(nombreCompleto)
                .email(email)
                .password(password)
                .build();
    }
}


    /*@Override
    public Usuario crearUsuario(String id, String nombreCompleto, String email) {
        return new Secretario(id, nombreCompleto, email, password);
    }*/

