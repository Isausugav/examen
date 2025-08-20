
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmDevuelta extends JFrame {

    JComboBox<String> cmbDenominacion;
    private JTextField txtActualizar;
    private JTextField txtDevolver;
    private JTable tblDistribucion;
    private JList<String> lstMuestra;

    private int[] Denominaciones = {20000, 10000, 2000, 1000, 500, 200, 50};
    private int[] Existencias = new int[Denominaciones.length];
    private String[] Encabezados = new String[]{"Cantidad", "Presentacion", "Denominación"};

    public FrmDevuelta() {
        setSize(600, 500);
        setTitle("Caja Registradora");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        JLabel lblDenominacion = new JLabel("Denominacion");
        lblDenominacion.setBounds(20, 20, 100, 25);
        getContentPane().add(lblDenominacion);

        cmbDenominacion = new JComboBox<>();
        for (int Denom : Denominaciones) {
            cmbDenominacion.addItem(String.valueOf(Denom));
        }

        cmbDenominacion.setBounds(130, 20, 120, 25);
        getContentPane().add(cmbDenominacion);

        JLabel lblActualizar = new JLabel("Actualizar Existencia");
        lblActualizar.setBounds(20, 60, 120, 25);
        getContentPane().add(lblActualizar);

        txtActualizar = new JTextField();
        txtActualizar.setBounds(150, 60, 50, 25);
        getContentPane().add(txtActualizar);

        JButton btnActualizar = new JButton("Actualizar Existencia:");
        btnActualizar.setBounds(210, 60, 170, 25);
        btnActualizar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                actualizarExistencia();
            }
        });
        getContentPane().add(btnActualizar);

        JLabel lblDevolver = new JLabel("Valor a Devolver:");
        lblDevolver.setBounds(40, 90, 120, 25);
        getContentPane().add(lblDevolver);

        txtDevolver = new JTextField();
        txtDevolver.setBounds(140, 90, 100, 25);
        getContentPane().add(txtDevolver);

        JButton btnDevolver = new JButton("Devolver");
        btnDevolver.setBounds(250, 90, 100, 25);
        btnDevolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                calcularDevolucion();
            }
        });
        getContentPane().add(btnDevolver);

        lstMuestra = new JList<>();
        JScrollPane spMuestra = new JScrollPane(lstMuestra);
        spMuestra.setBounds(10, 130, 200, 150);
        getContentPane().add(spMuestra);

        tblDistribucion = new JTable();
        JScrollPane spTabla = new JScrollPane(tblDistribucion);
        spTabla.setBounds(220, 130, 350, 150);
        getContentPane().add(spTabla);

        setVisible(true);
    }

    private void actualizarExistencia() {
        int index = cmbDenominacion.getSelectedIndex();
        try {
            int cantidad = Integer.parseInt(txtActualizar.getText());
            Existencias[index] = cantidad;
            JOptionPane.showMessageDialog(this, "Existencia actualizada correctamente.");
            mostrarMuestra();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Por favor, ingrese un número válido.");
        }
    }

    private void mostrarMuestra() {
        String[] datos = new String[Denominaciones.length];
        for (int i = 0; i < Denominaciones.length; i++) {
            datos[i] = Denominaciones[i] + " - " + Existencias[i];
        }
        lstMuestra.setListData(datos);
    }

    private void calcularDevolucion() {
        try {

            int monto = Integer.parseInt(txtDevolver.getText());
            int[] usadas = new int[Denominaciones.length];
            int montoRestante = monto;

            for (int i = 0; i < Denominaciones.length; i++) {

                if (montoRestante >= Denominaciones[i] && Existencias[i] > 0) {

                    int cantidad = Math.min(montoRestante / Denominaciones[i], Existencias[i]);
                    usadas[i] = cantidad;
                    montoRestante -= cantidad * Denominaciones[i];
                }
            }

            if (montoRestante == 0) {
                int filasConDatos = 0;
                for (int i = 0; i < Denominaciones.length; i++) {
                    if (usadas[i] > 0) {
                        filasConDatos++;
                    }
                }
                String[][] datosTabla = new String[filasConDatos][3];
                int filaActual = 0;

                for (int i = 0; i < Denominaciones.length; i++) {
                    if (usadas[i] > 0) {
                        datosTabla[filaActual][0] = String.valueOf(usadas[i]);

                        String presentacion = (Denominaciones[i] >= 1000) ? "billete" : "moneda";
                        datosTabla[filaActual][1] = presentacion;

                        datosTabla[filaActual][2] = String.valueOf(Denominaciones[i]);
                        filaActual++;
                    }
                }

                DefaultTableModel dtm = new DefaultTableModel(datosTabla, Encabezados);
                tblDistribucion.setModel(dtm);
            } else {

                JOptionPane.showMessageDialog(this,
                        "No se puede dar el cambio exacto con las Denominaciones disponibles.");
            }
        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this, "Por favor, ingrese un número válido.");
        }
    }

    public static void main(String[] args) {
        new FrmDevuelta();
    }

}
