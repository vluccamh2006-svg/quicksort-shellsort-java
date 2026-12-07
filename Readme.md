# QuickSort y ShellSort en Java

Implementación en Java de los algoritmos de ordenamiento **QuickSort** y **ShellSort** sobre arreglos de enteros, organizados dentro del paquete `Metodos_de_ordenamiento`.

## Estructura del proyecto

- `src/Metodos_de_ordenamiento/QuickSort.java`: ordenamiento por partición recursiva alrededor de un pivote.
- `src/Metodos_de_ordenamiento/ShellSort.java`: ordenamiento por inserción con reducción progresiva de intervalos (`gap`).

## Clonar, compilar y ejecutar localmente

1. Clona el repositorio:
2. Abre el proyecto en **IntelliJ IDEA** y asegúrate de tener un JDK configurado.
3. Abre `src/Metodos_de_ordenamiento/QuickSort.java` y ejecútalo con **Run** (`Shift + F10`).
4. Abre `src/Metodos_de_ordenamiento/ShellSort.java` y ejecútalo con **Run** (`Shift + F10`).

Si prefieres compilar y ejecutar desde terminal (estando dentro de `src`):
- Compilar: `javac Metodos_de_ordenamiento/QuickSort.java Metodos_de_ordenamiento/ShellSort.java`
- Ejecutar QuickSort: `java Metodos_de_ordenamiento.QuickSort`
- Ejecutar ShellSort: `java Metodos_de_ordenamiento.ShellSort`

## Salida en consola

### `QuickSort`

Original: [45, 12, 88, 23, 9, 67, 34, 18]
Ordenado: [9, 12, 18, 23, 34, 45, 67, 88]

Process finished with exit code 0

### `ShellSort`

Original: [45, 12, 88, 23, 9, 67, 34, 18]
Ordenado: [9, 12, 18, 23, 34, 45, 67, 88]

Process finished with exit code 0