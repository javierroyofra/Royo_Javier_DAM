package examen.royo.Javier.beans;

public class MuestraADN {
    private int id;
    private String codigo;
    private String tipo;
    private String fechaExtraccion;
    private Laboratorio laboratorio;
    private DetalleMuestraADN detalleMuestraADN;

    public MuestraADN(){
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getFechaExtraccion() {
        return fechaExtraccion;
    }

    public void setFechaExtraccion(String fechaExtraccion) {
        this.fechaExtraccion = fechaExtraccion;
    }

    public Laboratorio getLaboratorio() {
        if(laboratorio == null){
            laboratorio = new Laboratorio();
        }
        return laboratorio;
    }

    public void setLaboratorio(Laboratorio laboratorio) {
        this.laboratorio = laboratorio;
    }

    public DetalleMuestraADN getDetalleMuestraADN(){
        if (detalleMuestraADN == null){
            detalleMuestraADN = new DetalleMuestraADN();
        }
        return detalleMuestraADN;
    }

    public void setDetalleMuestraADN(DetalleMuestraADN detalleMuestraADN) {
        this.detalleMuestraADN = detalleMuestraADN;
    }

    @Override
    public String toString() {
        return "MuestraADN{" +
                "id=" + id +
                ", codigo='" + codigo + '\'' +
                ", tipo='" + tipo + '\'' +
                ", fechaExtraccion='" + fechaExtraccion + '\'' +
                ", laboratorio=" + laboratorio +
                '}';
    }
}
