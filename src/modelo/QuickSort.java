package modelo;

import java.util.ArrayList;

public class QuickSort {

    public static void ordenar(ArrayList<Predio> lista, String criterio) {
        quickSort(lista, 0, lista.size() - 1, criterio);
    }

    private static void quickSort(ArrayList<Predio> lista, int inicio, int fin, String criterio) {

        if (inicio < fin) {

            int indicePivote = partition(lista, inicio, fin, criterio);

            quickSort(lista, inicio, indicePivote - 1, criterio);
            quickSort(lista, indicePivote + 1, fin, criterio);
        }
    }

    private static int partition(ArrayList<Predio> lista, int inicio, int fin, String criterio) {

        String pivote = obtenerValor(lista.get(fin), criterio);

        int i = inicio - 1;

        for (int j = inicio; j < fin; j++) {

            String valorActual = obtenerValor(lista.get(j), criterio);

            if (valorActual.compareToIgnoreCase(pivote) <= 0) {

                i++;

                Predio temp = lista.get(i);
                lista.set(i, lista.get(j));
                lista.set(j, temp);
            }
        }

        Predio temp = lista.get(i + 1);
        lista.set(i + 1, lista.get(fin));
        lista.set(fin, temp);

        return i + 1;
    }

    private static String obtenerValor(Predio predio, String criterio) {

        switch (criterio.toLowerCase()) {

            case "npn":
                return predio.getNpn();

            case "municipio":
                return predio.getMunicipio();

            case "direccion":
                return predio.getDireccion();

            case "ficha":
                return predio.getNumeroFicha();

            default:
                return "";
        }
    }
}