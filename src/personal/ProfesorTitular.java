package personal;

public class ProfesorTitular extends Profesor {
    private String lineaDeInvestigacion;
    private boolean tieneBonoProductividad;
    private int aniosExperiencia;

    public ProfesorTitular(String nombre, String apellido, int edad, String correo) {
        super(nombre, apellido, edad, correo);
    }

    public String getLineaDeInvestigacion() {
        return lineaDeInvestigacion;
    }

    public void setLineaDeInvestigacion(String lineaDeInvestigacion) {
        this.lineaDeInvestigacion = lineaDeInvestigacion;
    }

    public boolean isTieneBonoProductividad() {
        return tieneBonoProductividad;
    }

    public void setTieneBonoProductividad(boolean tieneBonoProductividad) {
        this.tieneBonoProductividad = tieneBonoProductividad;
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    public void setAniosExperiencia(int aniosExperiencia) {
        this.aniosExperiencia = aniosExperiencia;
    }

    @Override
    public String toString() {
        return "=== PROFESOR TITULAR ===\n" +
                super.toString() + "\n" + // Llama a Profesor
                "Años de Experiencia: " + aniosExperiencia + " años\n" +
                "========================\n";
    }
}
