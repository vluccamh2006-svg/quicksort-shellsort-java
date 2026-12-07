package Metodos_de_ordenamiento;

/**
 * Clase que implementa el algoritmo de ordenamiento QuickSort.
 * Divide el arreglo eligiendo un pivote, coloca los elementos menores o iguales
 * a la izquierda y los mayores a la derecha, y ordena cada parte de forma recursiva.
 */
public class QuickSort {

    public static void ordenar(int[] arr, int bajo, int alto) {
        if (bajo < alto) {
            int indicePivote = particionar(arr, bajo, alto);

            // Ordenar subarreglo izquierdo y derecho
            ordenar(arr, bajo, indicePivote - 1);
            ordenar(arr, indicePivote + 1, alto);
        }
    }

    private static int particionar(int[] arr, int bajo, int alto) {
        int pivote = arr[alto];
        int i = bajo - 1;

        for (int j = bajo; j < alto; j++) {
            if (arr[j] <= pivote) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[alto];
        arr[alto] = temp;

        return i + 1;
    }

    public static void imprimirArreglo(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + (i < arr.length - 1 ? ", " : ""));
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        int[] datos = {45, 12, 88, 23, 9, 67, 34, 18};

        System.out.print("Original: ");
        imprimirArreglo(datos);

        ordenar(datos, 0, datos.length - 1);

        System.out.print("Ordenado: ");
        imprimirArreglo(datos);
    }
}