package uniquindio.edu.co.poo.model.factories;

import uniquindio.edu.co.poo.model.Usuario;
import uniquindio.edu.co.poo.model.Veterinario;

public class VeterinarioFactory implements UsuarioFactory {
    private final String id;
    private final String nombreCompleto;
    private final String email;
    private final String nLicencia;

    public VeterinarioFactory(String id, String nombreCompleto, String email, String nLicencia) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.email = email;
        this.nLicencia = nLicencia;
    }

    @Override
    public Usuario crearUsuario() {
        return new Veterinario.VeterinarioBuilder()
                .id(id)
                .nombreCompleto(nombreCompleto)
                .email(email)
                .nLicencia(nLicencia)
                .build();
    }
}
