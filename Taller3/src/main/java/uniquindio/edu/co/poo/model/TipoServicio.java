package uniquindio.edu.co.poo.model;

public enum TipoServicio {
    CONSULTA((byte)1), CIRUGIA((byte)2), VACUNACION((byte)3);
    private byte valor;

    private TipoServicio(byte valor) {
        this.valor = valor;
    }

    public byte getValor() {
        return valor;
    }

    public static TipoServicio getTipoServicio(byte valor) {
        for (TipoServicio tipoServicio : values()) {
            if (tipoServicio.getValor() == valor) {
                return tipoServicio;
            }
        }throw new IllegalArgumentException("[TipoServicio]Error: Valor invalido");
    }
}
