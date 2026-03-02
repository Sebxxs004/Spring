# Paradigma --> Inversión Of Control

## - Principio de Inversión Of Control (Teórico)

Cuando van a hacer un casting unas personas (Entre 300 o 400)
Las personas que hacen el casting llaman a preguntar si han quedado.
Los reclutadores invierten el control, para no recibir todo este colapso de llamadas, la inversión es "Yo te llamo si has pasado el casting".

## - Principio de Inversión of Control (Técnico)

Invierte el flujo de control del programa externalizando el control y manejo de objetos, con un agente externo (El framework).

### Ejemplo: Aplicación de consola

Aplicación quien controla:

1. Creación y uso de Objetos.

2. Llamada a Métodos.
Todo de forma secuencial, es cuando sabe en el momento justo donde debe gestionar estas llamadas y creaciones.

Cuando realizamos una aplicación gráfica, ya no es la aplicación quien gestiona esta, ya que en la aplicación gráfica entra la acción de los eventos o la interacción del usuario (Agente externo).

## Grafico de visualización de flujo

Inicial:
![alt text](image.png)
Consecuente a petición a Spring:
x|![alt text](image-1.png)

Config se puede crear con:

1. XML

2. Java Source Code

3. Java Annotations
