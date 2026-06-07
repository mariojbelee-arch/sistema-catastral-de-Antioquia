package modelo;

public class Predio {

    private String npn;
    private String municipio;
    private String direccion;
    private String numeroFicha;

    public Predio() {
    }

    public Predio(String npn, String municipio, String direccion, String numeroFicha) {
        this.npn = npn;
        this.municipio = municipio;
        this.direccion = direccion;
        this.numeroFicha = numeroFicha;
    }

    public String getNpn() {
        return npn;
    }

    public void setNpn(String npn) {
        this.npn = npn;
    }

    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNumeroFicha() {
        return numeroFicha;
    }

    public void setNumeroFicha(String numeroFicha) {
        this.numeroFicha = numeroFicha;
    }

    @Override
    public String toString() {
        return "Predio{" +
                "npn='" + npn + '\'' +
                ", municipio='" + municipio + '\'' +
                ", direccion='" + direccion + '\'' +
                ", numeroFicha='" + numeroFicha + '\'' +
                '}';
    }
}