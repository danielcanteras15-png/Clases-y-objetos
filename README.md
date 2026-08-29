# Tarea 3: Programación Orientada a Objetos - Contadores

Proyecto desarrollado en **Java** para cumplir con los requerimientos de la Tarea 3, aplicando los fundamentos de la Programación Orientada a Objetos (POO), manejo de estructuras dinámicas y organización tabular en consola.

---

## 📋 Descripción de la Tarea
El objetivo de este proyecto es modelar una entidad del mundo real mediante una clase con atributos, acciones y un constructor, instanciar 10 objetos diferentes, almacenarlos mediante un método de gestión y estructurar su visualización en una tabla directamente en la consola.

---

## 🛠️ Requisitos Técnicos Cumplidos
1. **Tema Seleccionado:** Contadores.
2. **Clase con Estructura Completa:**
    * **6 Atributos:** Nombre, RFC, Años de Experiencia, Sueldo Base, Número de Clientes y Especialidad.
    * **5 Acciones (Métodos):** Calcular impuestos, generar balance general, auditar empresa, actualizar cédula profesional y atender cliente.
    * **1 Constructor:** Para inicializar los datos de cada contador al instanciarlo.
3. **Instanciación:** Creación de 10 objetos distintos de tipo `Contador`.
4. **Gestión de Datos:** Una clase independiente (`GestorTablaContadores`) que recibe los objetos como insumos y los imprime en un formato de tabla estructurado.
5. **Ejecución en Main:** Invocación de las acciones y despliegue final de la tabla en consola.
6. **Comentarios Explicativos:** Código comentado línea por línea.

---

## 📂 Estructura del Código
El proyecto consta de un único archivo ejecutable (`Main.java`) que agrupa los siguientes componentes:
* **`class Contador`**: Modela las propiedades y comportamientos de un contador profesional.
* **`class GestorTablaContadores`**: Contiene la lógica para formatear y desplegar la colección de objetos en forma de tabla tabular usando `ArrayList`.
* **`public class Main`**: Punto de entrada del programa, donde se instancian los 10 objetos y se ejecutan los métodos de impresión.

---

## 🚀 Instrucciones de Ejecución

1. **Clonar o descargar** este repositorio en tu computadora.
2. Abre el proyecto en tu entorno de desarrollo favorito compatible con Java (como **IntelliJ IDEA**, Eclipse o NetBeans).
3. Asegúrate de tener configurado el **JDK de Java**.
4. Localiza y ejecuta el archivo principal:
   ```text
   Main.java