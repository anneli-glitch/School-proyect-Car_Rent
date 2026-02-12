README – Sistema de Arriendo de Vehículos con Cuotas

Empresa: Car-REnt

1. IDE utilizado

IDE: Apache NetBeans

Versión recomendada: NetBeans 12 o superior

Lenguaje: Java

JDK: Java SE 8 o superior

⚠️ Se recomienda ejecutar el proyecto exclusivamente en NetBeans para evitar problemas de configuración.

2. Consideraciones previas para el evaluador

Antes de ejecutar el programa, tenga en cuenta lo siguiente:

El proyecto fue desarrollado utilizando Programación Orientada a Objetos (POO) y Programación Orientada a Eventos (POE).

La interfaz gráfica fue implementada usando componentes estándar de Java (Swing).

El sistema utiliza ArrayList para la gestión de clientes, vehículos, arriendos y cuotas.

El sistema maneja archivos de persistencia para clientes, vehículos y arriendos con cuotas.

3. Apertura del proyecto en NetBeans

Abrir NetBeans.

Seleccionar Archivo → Abrir proyecto.

Ubicar la carpeta raíz del proyecto.

Abrir el proyecto y esperar a que NetBeans cargue las dependencias.

4. Clase principal (main)

El método main se encuentra en la clase principal del sistema.

Este método invoca la interfaz principal, desde donde se puede:

Arrendar vehículos con cuotas.

Pagar cuotas de arriendos existentes.

⚠️ Verifique que esta clase esté configurada como Clase Principal:

Clic derecho sobre el proyecto → Propiedades

Categoría Ejecutar

Seleccionar la clase que contiene el método main.

5. Archivos de datos

El sistema carga automáticamente los datos desde archivos al iniciar:

Clientes

Vehículos

Arriendos con cuotas

Estos datos son almacenados en ArrayList durante la ejecución.

Los archivos deben mantenerse en la ubicación original definida en el proyecto.

No modificar nombres ni extensiones de los archivos.

6. Consideraciones funcionales importantes

Para ingresar un arriendo:

El cliente debe estar vigente.

El vehículo debe tener condición D (Disponible).

Al guardar un arriendo exitoso:

El vehículo cambia su condición a A (Arrendado).

Se generan automáticamente las cuotas del arriendo.

Las cuotas:

Se numeran correlativamente desde 1.

Se inicializan con estado pagada = false.

El pago de cuotas se realiza desde la interfaz correspondiente, seleccionando:

Cliente

Arriendo

Número de cuota

Ejecutar pago

7. Uso de la interfaz

El sistema cuenta con una interfaz principal que incluye:

Barra de menús:

Arrendar con cuotas

Pagar cuota

Título e imagen representativa del sistema Car-REnt.

Todas las interacciones del usuario están controladas mediante eventos.

8. Validaciones y mensajes

Las validaciones de datos se realizan mediante métodos públicos en cada clase.

Los mensajes al usuario son generados a través de métodos específicos definidos en cada clase, indicando:

Mensaje

Tipo de mensaje (información, advertencia o error)

9. Ejecución del sistema

Para ejecutar el programa:

Clic derecho sobre el proyecto

Seleccionar Run / Ejecutar

El sistema iniciará mostrando la interfaz principal.

10. Observaciones finales

No modificar el código fuente ni la estructura del proyecto.

Ingresar datos válidos según lo solicitado por la interfaz.

El correcto funcionamiento depende de la carga exitosa de los archivos de datos.