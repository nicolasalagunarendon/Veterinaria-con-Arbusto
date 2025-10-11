package uniquindio.edu.co.poo.model;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public class Factura {
    private String id;
    private Cliente cliente;
    private Cita citaAsociada;
    private LocalDate fechaEmision;
    private TipoServicio tipoServicio;
    private float subtotal;
    private float impuesto;
    private float total;

    public Factura(FacturaBuilder builder) {
        this.id = UUID.randomUUID().toString();
        this.cliente = builder.cliente;
        this.citaAsociada = builder.citaAsociada;
        this.fechaEmision = LocalDate.now();
        this.tipoServicio = builder.tipoServicio;
        this.subtotal = builder.subtotal;
        this.impuesto = builder.impuesto;
        this.total = builder.total;
    }

    public static class FacturaBuilder {
        private Cliente cliente;
        private Cita citaAsociada;
        private LocalDate fechaEmision;
        private TipoServicio tipoServicio;
        private float subtotal;
        private float impuesto;
        private float total;

        public FacturaBuilder cliente(Cliente cliente) {
            this.cliente = cliente;
            return this;}

        public FacturaBuilder citaAsociada(Cita cita) {
            this.citaAsociada = cita;
            return this;}

        public FacturaBuilder fechaEmision(LocalDate fecha) {
            this.fechaEmision = fecha;
            return this;}

        public FacturaBuilder tipoServicio(TipoServicio tipoServicio) {
            this.tipoServicio = tipoServicio;
            return this;}

        public FacturaBuilder subtotal(float subtotal) {
            this.subtotal = subtotal;
            return this;}

        public FacturaBuilder impuesto(float impuesto) {
            this.impuesto = impuesto;
            return this;}

        public FacturaBuilder total(float total) {
            this.total = total;
            return this;}

        public Factura build() {
            return new Factura(this);
        }
    }

    public String getId() {
        return id;}

    public void setId(String id) {
        this.id = id;}

    public Cliente getCliente() {
        return cliente;}

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;}

    public Cita getCitaAsociada() {
        return citaAsociada;}

    public void setCitaAsociada(Cita citaAsociada) {
        this.citaAsociada = citaAsociada;}

    public LocalDate getFechaEmision() {
        return fechaEmision;}

    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;}

    public TipoServicio getTipoServicio() {
        return tipoServicio;}

    public void setTipoServicio(TipoServicio tipoServicio) {
        this.tipoServicio = tipoServicio;}

    public float getSubtotal() {
        return subtotal;}

    public void setSubtotal(float subtotal) {
        this.subtotal = subtotal;}

    public float getImpuesto() {
        return impuesto;}

    public void setImpuesto(float impuesto) {
        this.impuesto = impuesto;}

    public float getTotal() {
        return total;}

    public void setTotal(float total) {
        this.total = total;}

    public String getInfo(){
        return "ID: " + id + "\nCliente: " + cliente + "\nCita asociada: " + citaAsociada + "\nFecha emisión: " +
                fechaEmision + "\nTipo de Servicio aplicado: " + tipoServicio + "\nSubtotal: " + subtotal +
                "\nImpuestos: " + impuesto + "\nTotal: " + total;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Factura f = (Factura) o;
        return Objects.equals(id, f.getId()) &&
                Objects.equals(cliente, f.getCliente()) &&
                Objects.equals(citaAsociada, f.getCitaAsociada()) &&
                Objects.equals(fechaEmision, f.getFechaEmision()) &&
                Objects.equals(tipoServicio, f.getTipoServicio()) &&
                Objects.equals(subtotal, f.getSubtotal()) &&
                Objects.equals(impuesto, f.getImpuesto()) &&
                Objects.equals(total, f.getTotal());
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, cliente, citaAsociada, fechaEmision, tipoServicio, subtotal, impuesto, total);
    }
}
