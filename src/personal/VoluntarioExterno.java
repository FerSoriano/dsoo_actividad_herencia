package personal;

public class VoluntarioExterno extends Voluntario {
    private String empresaOInstitucionOrigen;
    private boolean tieneSeguroMedicoExterno;
    private String numeroGafete;

    public VoluntarioExterno(String nombre, String apellido, int edad, String correo) {
        super(nombre, apellido, edad, correo);
    }

    public String getEmpresaOInstitucionOrigen() {
        return empresaOInstitucionOrigen;
    }

    public void setEmpresaOInstitucionOrigen(String empresaOInstitucionOrigen) {
        this.empresaOInstitucionOrigen = empresaOInstitucionOrigen;
    }

    public boolean isTieneSeguroMedicoExterno() {
        return tieneSeguroMedicoExterno;
    }

    public void setTieneSeguroMedicoExterno(boolean tieneSeguroMedicoExterno) {
        this.tieneSeguroMedicoExterno = tieneSeguroMedicoExterno;
    }

    public String getNumeroGafete() {
        return numeroGafete;
    }

    public void setNumeroGafete(String numeroGafete) {
        this.numeroGafete = numeroGafete;
    }

    @Override
    public String toString() {
        return "=== VOLUNTARIO EXTERNO ===\n" +
                super.toString() + "\n" +
                "Institución Origen: " + empresaOInstitucionOrigen + "\n" +
                "No. Gafete: " + numeroGafete + "\n" +
                "Seguro Médico: " + (tieneSeguroMedicoExterno ? "Sí" : "No") + "\n" +
                "==========================\n";
    }
}
