package personal;

import java.util.List;

public abstract class Profesor extends Asalariado {
    private String departamentoAcademico;
    private String gradoAcademico;
    private List<Integer> materiasAsignadas;

    public Profesor(String nombre, String apellido, int edad, String correo) {
        super(nombre, apellido, edad, correo);
    }

    public String getDepartamentoAcademico() {
        return departamentoAcademico;
    }

    public void setDepartamentoAcademico(String departamentoAcademico) {
        this.departamentoAcademico = departamentoAcademico;
    }

    public String getGradoAcademico() {
        return gradoAcademico;
    }

    public void setGradoAcademico(String gradoAcademico) {
        this.gradoAcademico = gradoAcademico;
    }

    public List<Integer> getMateriasAsignadas() {
        return materiasAsignadas;
    }

    public void setMateriasAsignadas(List<Integer> materiasAsignadas) {
        this.materiasAsignadas = materiasAsignadas;
    }

    @Override
    public String toString() {
        return super.toString() + "\n" +
                "Depto. Académico: " + departamentoAcademico;
    }
}
