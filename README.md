# 🏫 Sistema de Registro de Personal Institucional

Este proyecto es una aplicación de consola en Java diseñada para modelar la estructura del personal dentro de una institución educativa. Su objetivo principal es demostrar la correcta aplicación de los pilares de la **Programación Orientada a Objetos (POO)**.

## 🚀 Conceptos Aplicados
- **Herencia:** Jerarquía multinivel para evitar la repetición de código (DRY).
- **Clases Abstractas:** Modelado de entidades genéricas (`Persona`, `Asalariado`, `Voluntario`) que no deben ser instanciadas directamente.
- **Polimorfismo:** Sobrescritura del método `toString()` a través de la jerarquía para formatear la salida en consola.
- **Encapsulamiento:** Uso de modificadores de acceso (`private`, `protected`) y métodos constructores/setters.

## 🗂️ Arquitectura de Clases
El sistema se divide en dos grandes ramas de personal que heredan de una clase base común:

* `Persona` (Clase Abstracta)
    * `Asalariado` (Clase Abstracta)
        * 🏢 `PersonalAdmvo`
        * `Profesor` (Clase Abstracta)
            * 🎓 `ProfesorTitular`
            * 🎓 `ProfesorInterino`
    * `Voluntario` (Clase Abstracta)
        * 🤝 `VoluntarioMiembro` (Estudiantes/Internos)
        * 🤝 `VoluntarioExterno` (Apoyo de otras instituciones)

## 💻 Cómo ejecutar el proyecto
1. Clona este repositorio en tu máquina local.
2. Abre el proyecto en tu IDE favorito (IntelliJ IDEA, Eclipse, NetBeans) o compílalo desde la terminal.
3. Ejecuta la clase `Main.java` ubicada en el paquete raíz.
4. La consola mostrará el registro estructurado de los diferentes tipos de personal instanciados.

## 🛠️ Tecnologías
* Java (JDK 8 o superior)