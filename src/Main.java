import java.time.LocalDate;
import personal.*;

public class Main {
    public static void main(String[] args) {

        System.out.println("REGISTRO DE PERSONAL INSTITUCIONAL\n");

        // Personal Administrativo
        PersonalAdmvo admin = new PersonalAdmvo( "Javier", "Lopez", 42, "javier@email.com");
        admin.setSalarioMensual(12000.00);
        admin.setDepartamento("Recursos Humanos");
        admin.setTelefono("331255596");

        // Profesores
        ProfesorTitular profeTitular = new ProfesorTitular("Carlos", "Ruiz", 58, "carlos@email.com");
        profeTitular.setSalarioMensual(25000.00);
        profeTitular.setDepartamentoAcademico("Ciencias Básicas");
        profeTitular.setAniosExperiencia(30);

        ProfesorInterino profeInterino = new ProfesorInterino("Sofia", "Luna", 33, "sofia@email.com");
        profeInterino.setSalarioMensual(15000.00);
        profeInterino.setDepartamentoAcademico("Sistemas");
        profeInterino.setHorasContratadas(20);

        // Voluntarios
        VoluntarioMiembro volMiembro = new VoluntarioMiembro("Esteban", "Vazquez", 18, "esteban@email.com");
        volMiembro.setCreditosAcademicosObtenidos(20);
        volMiembro.setRolPrincipal("Estudiante 6to Semestre");
        volMiembro.setMatriculaInterna("19200543");
        volMiembro.setHorasAportadas(40);
        volMiembro.setProyectoAsignado("Dando sonrisas");
        volMiembro.setRecibeCertificado(true);

        VoluntarioExterno volExterno = new VoluntarioExterno("Maria", "Torres", 21, "maria@email.com");
        volExterno.setTieneSeguroMedicoExterno(true);
        volExterno.setEmpresaOInstitucionOrigen("Cruz Roja");
        volExterno.setNumeroGafete("V-8842");
        volExterno.setHorasAportadas(10);
        volExterno.setProyectoAsignado("Salvando Vidas");


        System.out.println("1. Administrativo: " + admin);
        System.out.println("2. Profesor Titular: " + profeTitular);
        System.out.println("3. Profesor Interino: " + profeInterino);
        System.out.println("4. Voluntario Interno: " + volMiembro);
        System.out.println("5. Voluntario Externo: " + volExterno);
    }
}