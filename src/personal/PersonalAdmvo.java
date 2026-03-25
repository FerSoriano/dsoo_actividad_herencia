package personal;

public class PersonalAdmvo extends Asalariado {
    private String departamento;
    private boolean sindicato;
    private String telefono;

    public PersonalAdmvo(String nombre, String apellido, int edad, String correo) {
        super(nombre, apellido, edad, correo);
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public boolean isSindicato() {
        return sindicato;
    }

    public void setSindicato(boolean sindicato) {
        this.sindicato = sindicato;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "=== PERSONAL ADMINISTRATIVO ===\n" +
                super.toString() + "\n" + // Llama a Asalariado (que llama a Miembro)
                "Departamento: " + departamento + "\n" +
                "Teléfono: " + telefono + "\n" +
                "===============================\n";
    }
}
