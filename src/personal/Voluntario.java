package personal;

public abstract class Voluntario extends Persona {
    private int horasAportadas;
    private String proyectoAsignado;
    private boolean recibeCertificado;

    public Voluntario(String nombre, String apellido, int edad, String correo) {
        super(nombre, apellido, edad, correo);
    }

    public int getHorasAportadas() {
        return horasAportadas;
    }

    public void setHorasAportadas(int horasAportadas) {
        this.horasAportadas = horasAportadas;
    }

    public String getProyectoAsignado() {
        return proyectoAsignado;
    }

    public void setProyectoAsignado(String proyectoAsignado) {
        this.proyectoAsignado = proyectoAsignado;
    }

    public boolean isRecibeCertificado() {
        return recibeCertificado;
    }

    public void setRecibeCertificado(boolean recibeCertificado) {
        this.recibeCertificado = recibeCertificado;
    }

    @Override
    public String toString() {
        return super.toString() + "\n" +
                "Horas Aportadas: " + horasAportadas + " hrs\n" +
                "Proyecto Asignado: " + proyectoAsignado + "\n" +
                "Recibe Certificado: " + (recibeCertificado ? "Sí" : "No");
    }
}
