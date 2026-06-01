package examen.royo.Javier.beans;

public class DetalleMuestraADN {
    private int id;
    private boolean mutacionDetectada;
    private int porcentajeCoincidencia;
    private String observaciones;

    public DetalleMuestraADN() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isMutacionDetectada() {
        return mutacionDetectada;
    }

    public void setMutacionDetectada(boolean mutacionDetectada) {
        this.mutacionDetectada = mutacionDetectada;
    }

    public int getPorcentajeCoincidencia() {
        return porcentajeCoincidencia;
    }

    public void setPorcentajeCoincidencia(int porcentajeCoincidencia) {
        this.porcentajeCoincidencia = porcentajeCoincidencia;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    @Override
    public String toString() {
        return "DetalleMuestraADN{" +
                "id=" + id +
                ", mutacionDetectada=" + mutacionDetectada +
                ", porcentajeCoincidencia=" + porcentajeCoincidencia +
                ", observaciones='" + observaciones + '\'' +
                '}';
    }
}
