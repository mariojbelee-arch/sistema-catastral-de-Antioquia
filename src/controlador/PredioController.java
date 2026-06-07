package controlador;

import modelo.ArchivoPredioDAO;
import modelo.BusquedaBinaria;
import modelo.Predio;

import java.util.ArrayList;

public class PredioController {

    private ArrayList<Predio> listaPredios;
    private double tiempoBusqueda;

    public PredioController() {
        listaPredios = new ArrayList<>();
        tiempoBusqueda = 0;
    }

    public void cargarArchivo(String ruta) {

        ArchivoPredioDAO dao = new ArchivoPredioDAO();

        listaPredios = dao.cargarCSV(ruta);

        System.out.println("================================");
        System.out.println("Archivo cargado correctamente");
        System.out.println("Registros cargados: " + listaPredios.size());
        System.out.println("================================");

        if (!listaPredios.isEmpty()) {

            System.out.println("Primer registro:");

            Predio p = listaPredios.get(0);

            System.out.println("NPN: " + p.getNpn());
            System.out.println("Municipio: " + p.getMunicipio());
            System.out.println("Direccion: " + p.getDireccion());
            System.out.println("Ficha: " + p.getNumeroFicha());
        }
    }

    public ArrayList<Predio> buscar(String criterio, String valorBuscado) {

        ArrayList<Predio> resultados = new ArrayList<>();

        if (listaPredios == null || listaPredios.isEmpty()) {
            return resultados;
        }

        long inicio = System.nanoTime();


        resultados = BusquedaBinaria.buscar(
                listaPredios,
                criterio,
                valorBuscado
        );

        long fin = System.nanoTime();

        tiempoBusqueda = (fin - inicio) / 1000000.0;

        System.out.println("--------------------------------");
        System.out.println("Criterio: " + criterio);
        System.out.println("Valor buscado: " + valorBuscado);
        System.out.println("Resultados encontrados: " + resultados.size());
        System.out.println("Tiempo: " + tiempoBusqueda + " ms");
        System.out.println("--------------------------------");

        return resultados;
    }

    public ArrayList<Predio> getListaPredios() {
        return listaPredios;
    }

    public int getCantidadPredios() {
        return listaPredios.size();
    }

    public double getTiempoBusqueda() {
        return tiempoBusqueda;
    }

    public boolean hayDatos() {
        return listaPredios != null && !listaPredios.isEmpty();
    }
}