package modelo;

import java.util.ArrayList;

public class BusquedaBinaria {

    public static ArrayList<Predio> buscar(
            ArrayList<Predio> lista,
            String criterio,
            String valorBuscado) {

        ArrayList<Predio> resultados = new ArrayList<>();

        valorBuscado = valorBuscado.toLowerCase().trim();

        for (Predio p : lista) {

            String valor = obtenerValor(p, criterio)
                    .toLowerCase()
                    .trim();

            if (valor.contains(valorBuscado)) {
                resultados.add(p);
            }
        }

        return resultados;
    }

    private static String obtenerValor(
            Predio predio,
            String criterio) {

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