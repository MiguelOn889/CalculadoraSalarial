# 📊 Calculadora de Salario

## 📝 Descripción
Este proyecto es una aplicación de escritorio en Java que permite calcular el salario neto de un empleado, considerando ingresos adicionales, horas extras y deducciones como salud, pensión y préstamos.

La aplicación utiliza Java Swing para la interfaz gráfica y sigue el patrón MVC (Modelo-Vista-Controlador) para una mejor organización del código.

## ✨ Características
- ✅ Cálculo automático del salario neto.
- 📉 Consideración de deducciones (salud, pensión, préstamos, sindicato).
- ⏳ Inclusión de horas extras y otros ingresos adicionales.
- 🎨 Interfaz gráfica intuitiva con validaciones de datos.

## 🛠 Tecnologías Utilizadas
- 💻 **Lenguaje:** Java
- 🖥 **Interfaz gráfica:** Swing
- 🏗 **Paradigma:** Programación Orientada a Objetos (POO)
- 🛠 **Herramientas:** IntelliJ IDEA, JDK 17

## 🚀 Instalación y Ejecución
### 📌 Requisitos
- ☕ Java Development Kit (JDK) 17 o superior
- 🖥 IntelliJ IDEA o cualquier otro IDE compatible con Java

### 🔧 Pasos para ejecutar la aplicación
1. 📥 Clonar o descargar el proyecto.
2. 📂 Abrir el proyecto en IntelliJ IDEA.
3. ▶️ Compilar y ejecutar el archivo `main` dentro del paquete principal.
4. 🏆 La aplicación se abrirá en una ventana gráfica donde se podrá ingresar la información del empleado y calcular el salario.

## 📂 Estructura del Proyecto
📌 **Principales Clases y Responsabilidades:**
- 🎨 `CalculadoraView.java`: Maneja la interfaz gráfica del usuario.
- 🎮 `CalculadoraController.java`: Controla la lógica de la aplicación y conecta la vista con el modelo.
- 💰 `Pago.java`: Calcula el salario neto del empleado.
- 💳 `Deducibles.java`: Maneja los descuentos aplicables al salario.
- ⏳ `Extras.java`: Calcula los ingresos adicionales como horas extras.
- ✅ `Validaciones.java`: Verifica que los datos ingresados sean correctos.
- 🔢 `FormatoNumerico.java`: Se encarga del formateo y conversión de números.

## 📜 Reglas de Negocio Implementadas
🔹 **Horas Extras:** Se calculan con base en el salario base y el tipo de hora extra trabajada (diurna, nocturna, festiva).  
🔹 **Deducciones:** Se aplican descuentos obligatorios como salud (4%) y pensión (4%).  
🔹 **Subsidio de Transporte:** Se otorga solo si el salario es inferior a un umbral definido por la ley.  
🔹 **Retención en la Fuente:** Se aplica si el salario supera un determinado monto.

## 🎯 Uso
1. 🏁 Iniciar la aplicación.
2. ✍️ Ingresar los datos del empleado, incluyendo sueldo base, horas extras y otros factores.
3. 🔢 Presionar el botón de calcular para obtener el salario final.
4. 📊 Visualizar los detalles del cálculo en la interfaz.

## 🔮 Mejoras Futuras
- 🗄 Agregar persistencia de datos con una base de datos MySQL.
- 📄 Implementar generación de reportes en PDF.
- 🎨 Mejorar la interfaz gráfica con JavaFX para una experiencia más moderna.


## Contacto

Desarrollador: **Miguel Velasco**  
Correo electrónico: [velasco882@gmail.com](mailto:velasco882@gmail.com)  
Repositorio: [https://github.com/MiguelOn889/CalculadoraSalarial](https://github.com/MiguelOn889/ChangeMon)
