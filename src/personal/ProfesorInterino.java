package personal;

import java.time.LocalDate;

public class ProfesorInterino extends Profesor{
    private LocalDate fechaFinContrato;
    private String motivoInterinato;
    private int horasContratadas;

    public ProfesorInterino(String nombre, String apellido, int edad, String correo) {
        super(nombre, apellido, edad, correo);
    }


    public LocalDate getFechaFinContrato() {
        return fechaFinContrato;
    }

    public void setFechaFinContrato(LocalDate fechaFinContrato) {
        this.fechaFinContrato = fechaFinContrato;
    }

    public String getMotivoInterinato() {
        return motivoInterinato;
    }

    public void setMotivoInterinato(String motivoInterinato) {
        this.motivoInterinato = motivoInterinato;
    }

    public int getHorasContratadas() {
        return horasContratadas;
    }

    public void setHorasContratadas(int horasContratadas) {
        this.horasContratadas = horasContratadas;
    }

    @Override
    public String toString() {
        return "=== PROFESOR INTERINO ===\n" +
                super.toString() + "\n" + // Llama a Profesor
                "Horas Contratadas: " + horasContratadas + " hrs\n" +
                "=========================\n";
    }
}
