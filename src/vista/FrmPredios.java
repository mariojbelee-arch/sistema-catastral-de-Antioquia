package vista;

import controlador.PredioController;
import modelo.Predio;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;

public class FrmPredios extends JFrame {

    private PredioController controller;

    private JButton btnCargar;
    private JButton btnBuscar;

    private JTextField txtBuscar;

    private JComboBox<String> cbCriterio;

    private JTable tabla;
    private DefaultTableModel modeloTabla;

    private JLabel lblRegistros;
    private JLabel lblTiempo;

    public FrmPredios() {

        controller = new PredioController();

        setTitle("Sistema Catastral Antioquia");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        inicializarComponentes();

        setVisible(true);
    }

    private void inicializarComponentes() {

        setLayout(new BorderLayout());

        JPanel panelSuperior = new JPanel();

        btnCargar = new JButton("Cargar CSV");

        cbCriterio = new JComboBox<>();

        cbCriterio.addItem("npn");
        cbCriterio.addItem("municipio");
        cbCriterio.addItem("direccion");
        cbCriterio.addItem("ficha");

        txtBuscar = new JTextField(20);

        btnBuscar = new JButton("Buscar");

        panelSuperior.add(btnCargar);
        panelSuperior.add(new JLabel("Criterio:"));
        panelSuperior.add(cbCriterio);
        panelSuperior.add(new JLabel("Buscar:"));
        panelSuperior.add(txtBuscar);
        panelSuperior.add(btnBuscar);

        add(panelSuperior, BorderLayout.NORTH);

        modeloTabla = new DefaultTableModel();

        modeloTabla.addColumn("NPN");
        modeloTabla.addColumn("Municipio");
        modeloTabla.addColumn("Dirección");
        modeloTabla.addColumn("Ficha");

        tabla = new JTable(modeloTabla);

        JScrollPane scroll = new JScrollPane(tabla);

        add(scroll, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel();

        lblRegistros = new JLabel("Registros cargados: 0");

        lblTiempo = new JLabel("Tiempo: 0 ms");

        panelInferior.add(lblRegistros);
        panelInferior.add(lblTiempo);

        add(panelInferior, BorderLayout.SOUTH);

        btnCargar.addActionListener(e -> cargarArchivo());

        btnBuscar.addActionListener(e -> buscar());
    }

    private void cargarArchivo() {

        JFileChooser selector = new JFileChooser();

        int opcion = selector.showOpenDialog(this);

        if (opcion == JFileChooser.APPROVE_OPTION) {

            File archivo = selector.getSelectedFile();

            controller.cargarArchivo(
                    archivo.getAbsolutePath()
            );

            lblRegistros.setText(
                    "Registros cargados: "
                            + controller.getCantidadPredios()
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Archivo cargado correctamente"
            );
        }
    }

    private void buscar() {

        if (!controller.hayDatos()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Primero debe cargar un archivo CSV"
            );

            return;
        }

        String criterio =
                cbCriterio.getSelectedItem().toString();

        String valor =
                txtBuscar.getText().trim();

        if (valor.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese un valor para buscar"
            );

            return;
        }

        ArrayList<Predio> resultados =
                controller.buscar(
                        criterio,
                        valor
                );

        llenarTabla(resultados);

        lblTiempo.setText(
                "Tiempo: "
                        + controller.getTiempoBusqueda()
                        + " ms"
        );

        JOptionPane.showMessageDialog(
                this,
                "Resultados encontrados: "
                        + resultados.size()
        );
    }

    private void llenarTabla(
            ArrayList<Predio> lista) {

        modeloTabla.setRowCount(0);

        for (Predio p : lista) {

            modeloTabla.addRow(
                    new Object[]{
                            p.getNpn(),
                            p.getMunicipio(),
                            p.getDireccion(),
                            p.getNumeroFicha()
                    }
            );
        }
    }
}