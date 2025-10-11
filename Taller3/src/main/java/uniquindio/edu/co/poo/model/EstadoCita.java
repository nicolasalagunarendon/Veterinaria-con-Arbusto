package uniquindio.edu.co.poo.model;

public enum EstadoCita {
    PROGRAMADA((byte)1), COMPLETADA((byte)2), CANCELADA((byte)3);
    private byte valor;

    EstadoCita(byte valor){
        this.valor = valor;
    }

    public byte getValor(){
        return this.valor;
    }

    public static EstadoCita getEstadoCita(byte valor){
        for(EstadoCita estadoCita: values()){
            if(estadoCita.getValor() == valor){
                return estadoCita;
            }
        }throw new IllegalArgumentException("[EstadoCita]Error: valor discapacitado");
    }



}
