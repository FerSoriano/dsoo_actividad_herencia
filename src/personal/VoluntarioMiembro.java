package personal;

public class VoluntarioMiembro extends Voluntario {
    private String rolPrincipal;
    private int creditosAcademicosObtenidos;
    private String matriculaInterna;

    public VoluntarioMiembro(String nombre, String apellido, int edad, String correo) {
        super(nombre, apellido, edad, correo);
    }

    public String getRolPrincipal() {
        return rolPrincipal;
    }

    public void setRolPrincipal(String rolPrincipal) {
        this.rolPrincipal = rolPrincipal;
    }

    public int getCreditosAcademicosObtenidos() {
        return creditosAcademicosObtenidos;
    }

    public void setCreditosAcademicosObtenidos(int creditosAcademicosObtenidos) {
        this.creditosAcademicosObtenidos = creditosAcademicosObtenidos;
    }

    public String getMatriculaInterna() {
        return matriculaInterna;
    }

    public void setMatriculaInterna(String matriculaInterna) {
        this.matriculaInterna = matriculaInterna;
    }

    @Override
    public String toString() {
        return "=== VOLUNTARIO INTERNO ===\n" +
                super.toString() + "\n" +
                "Rol Principal: " + rolPrincipal + "\n" +
                "Matrícula: " + matriculaInterna + "\n" +
                "Créditos Obtenidos: " + creditosAcademicosObtenidos + "\n" +
                "==========================\n";
    }
}
