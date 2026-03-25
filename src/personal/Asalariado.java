package personal;

public abstract class Asalariado extends Persona {
    private double salarioMensual;
    private String numeroSeguridadSocial;
    private String cuentaBancaria;

    public Asalariado(String nombre, String apellido, int edad, String correo) {
        super(nombre, apellido, edad, correo);
    }

    public double getSalarioMensual() {
        return salarioMensual;
    }

    public void setSalarioMensual(double salarioMensual) {
        this.salarioMensual = salarioMensual;
    }

    public String getNumeroSeguridadSocial() {
        return numeroSeguridadSocial;
    }

    public void setNumeroSeguridadSocial(String numeroSeguridadSocial) {
        this.numeroSeguridadSocial = numeroSeguridadSocial;
    }

    public String getCuentaBancaria() {
        return cuentaBancaria;
    }

    public void setCuentaBancaria(String cuentaBancaria) {
        this.cuentaBancaria = cuentaBancaria;
    }

    @Override
    public String toString() {
        return super.toString() + "\n" +
                "Salario Mensual: $" + salarioMensual;
    }
}
