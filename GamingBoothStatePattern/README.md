Patrón State - Cabina Gamer Inteligente

caso de estudio

El proyecto representa una cabina gamer inteligente utilizada en una sala e-sports.

La cabina cambia su comportamiento dependiendo del estado en el que se encuentre.

Estados

- Disponible
- Reservada
- En uso
- En limpieza
- Mantenimiento

 Aplicación del patrón State

El patrón State permite que un objeto cambie su comportamiento cuando cambia su estado interno.

En este proyecto:

- Contexto: GamingBooth
- Interfaz State: GamingBoothState
- Estados concretos:
  - AvailableState
  - ReservedState
  - InUseState
  - CleaningState
  - MaintenanceState

 Ventajas aplicadas

- Elimina condicionales complejos.
- Separa la lógica de cada estado.
- Facilita agregar nuevos estados.
- Mantiene el código organizado.
- Aplica Programación Orientada a Objetos.

 Ejecución Java

```bash
javac Main.java
java Main