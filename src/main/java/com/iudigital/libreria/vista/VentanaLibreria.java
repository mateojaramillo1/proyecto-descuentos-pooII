/**
 * VentanaLibreria.java
 * Aqui arme la interfaz grafica en Swing con JFrame y JPanel. Solo pido los datos
 * y muestro los resultados en el JTextArea para mantener separada la vista de la logica.
 */
package com.iudigital.libreria.vista;

import com.iudigital.libreria.descuento.CatalogoReglas;
import com.iudigital.libreria.descuento.MontoInvalidoException;
import com.iudigital.libreria.descuento.ReglaDescuento;
import com.iudigital.libreria.descuento.ResultadoDescuento;
import com.iudigital.libreria.descuento.ServicioDescuento;
import com.iudigital.libreria.modelo.Carrito;
import com.iudigital.libreria.modelo.Catalogo;
import com.iudigital.libreria.modelo.Producto;
import com.iudigital.libreria.persistencia.ConexionSqlite;
import com.iudigital.libreria.persistencia.EstadoConexion;
import com.iudigital.libreria.persistencia.VentaDao;
import com.iudigital.libreria.persistencia.VentaRegistrada;
import com.iudigital.libreria.util.ExportadorCsv;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.IOException;
import java.nio.file.Path;
import java.sql.SQLException;
import java.util.List;

public class VentanaLibreria extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final Color VERDE_OSCURO = new Color(33, 84, 66);

    private final JComboBox<Producto> cmbProductos = new JComboBox<>();
    private final JComboBox<ReglaDescuento> cmbReglas = new JComboBox<>();
    private final JTextField txtMonto = new JTextField("0");
    private final JTextArea txtSalida = new JTextArea();
    private final JLabel lblTotal = new JLabel("Total a pagar: -", SwingConstants.CENTER);

    private final JButton btnAgregar = new JButton("Agregar al carrito");
    private final JButton btnQuitar = new JButton("Quitar ultimo");
    private final JButton btnCalcular = new JButton("Calcular descuento");
    private final JButton btnNueva = new JButton("Nueva venta");
    private final JButton btnHistorial = new JButton("Historial y CSV");

    private final Carrito carrito = new Carrito();
    private final ServicioDescuento servicio = new ServicioDescuento();
    private final ConexionSqlite conexion = new ConexionSqlite();
    private final VentaDao ventaDao = new VentaDao(conexion);
    private final ExportadorCsv exportador = new ExportadorCsv();

    private boolean baseDisponible;

    public VentanaLibreria() {
        super("Libreria Universitaria - Descuentos");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        Catalogo.productos().forEach(cmbProductos::addItem);
        CatalogoReglas.vigentes().forEach(cmbReglas::addItem);
        cmbReglas.setSelectedIndex(1);

        add(crearEncabezado(), BorderLayout.NORTH);
        add(crearCuerpo(), BorderLayout.CENTER);
        add(crearPie(), BorderLayout.SOUTH);

        asignarEventos();
        revisarBaseDeDatos();

        setSize(860, 640);
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
    }


    private JPanel crearEncabezado() {
        JLabel titulo = new JLabel("Libreria Universitaria ", SwingConstants.CENTER);
        titulo.setFont(new Font(Font.SERIF, Font.BOLD, 24));
        titulo.setForeground(Color.WHITE);

        JLabel subtitulo = new JLabel("sistema de venta de libros", SwingConstants.CENTER);
        subtitulo.setForeground(new Color(220, 235, 228));

        JPanel panel = new JPanel(new GridLayout(2, 1));
        panel.setBackground(VERDE_OSCURO);
        panel.setBorder(BorderFactory.createEmptyBorder(12, 10, 12, 10));
        panel.add(titulo);
        panel.add(subtitulo);
        return panel;
    }

    private JPanel crearCuerpo() {
        JPanel formulario = new JPanel(new GridLayout(3, 2, 10, 10));
        formulario.setBorder(BorderFactory.createTitledBorder("Datos de la venta"));
        formulario.add(new JLabel("Producto del catalogo"));
        formulario.add(cmbProductos);
        formulario.add(new JLabel("Promocion o tipo de cliente"));
        formulario.add(cmbReglas);
        formulario.add(new JLabel("Monto de la compra ($)"));
        formulario.add(txtMonto);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        botones.add(btnAgregar);
        botones.add(btnQuitar);
        botones.add(btnCalcular);
        botones.add(btnNueva);
        botones.add(btnHistorial);

        JPanel arriba = new JPanel(new BorderLayout(6, 6));
        arriba.add(formulario, BorderLayout.CENTER);
        arriba.add(botones, BorderLayout.SOUTH);

        txtSalida.setEditable(false);
        txtSalida.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        txtSalida.setMargin(new java.awt.Insets(6, 8, 6, 8));
        JScrollPane scroll = new JScrollPane(txtSalida);
        scroll.setBorder(BorderFactory.createTitledBorder("Resultado y mensajes"));

        JPanel cuerpo = new JPanel(new BorderLayout(6, 6));
        cuerpo.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
        cuerpo.add(arriba, BorderLayout.NORTH);
        cuerpo.add(scroll, BorderLayout.CENTER);
        return cuerpo;
    }

    private JPanel crearPie() {
        lblTotal.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        lblTotal.setForeground(VERDE_OSCURO);
        lblTotal.setOpaque(true);
        lblTotal.setBackground(new Color(232, 241, 236));
        lblTotal.setBorder(BorderFactory.createEmptyBorder(12, 10, 12, 10));

        JPanel pie = new JPanel(new BorderLayout());
        pie.setBorder(BorderFactory.createEmptyBorder(0, 12, 12, 12));
        pie.add(lblTotal, BorderLayout.CENTER);
        return pie;
    }

    private void asignarEventos() {
        btnAgregar.addActionListener(e -> agregarProducto());
        btnQuitar.addActionListener(e -> quitarUltimo());
        btnCalcular.addActionListener(e -> calcular());
        btnNueva.addActionListener(e -> nuevaVenta());
        btnHistorial.addActionListener(e -> mostrarHistorial());
    }

    // aqui programe los metodos que se ejecutan con los botones

    private void revisarBaseDeDatos() {
        EstadoConexion estado = conexion.probar();
        baseDisponible = estado.conectada();
        btnHistorial.setEnabled(baseDisponible);

        mostrar(estado.mensaje());
        if (!baseDisponible) {
            mostrar("Aun asi puede calcular descuentos, pero la venta no se guardara.");
        }
        mostrar("");
    }

    private void agregarProducto() {
        Producto producto = (Producto) cmbProductos.getSelectedItem();
        carrito.agregar(producto);
        actualizarMonto();
        mostrar("+ " + producto.detalle() + "  $" + pesos(producto.getPrecio()));
        mostrar("  Carrito: " + carrito.cantidad() + " producto(s), subtotal $" + pesos(carrito.subtotal()));
        mostrar("");
    }

    private void quitarUltimo() {
        if (!carrito.quitarUltimo()) {
            mostrar("El carrito ya esta vacio.");
            mostrar("");
            return;
        }
        actualizarMonto();
        mostrar("Se quito el ultimo producto. Subtotal $" + pesos(carrito.subtotal()));
        mostrar("");
    }

    private void calcular() {
        double subtotal;
        try {
            subtotal = servicio.interpretarMonto(txtMonto.getText());
        } catch (MontoInvalidoException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Monto invalido", JOptionPane.WARNING_MESSAGE);
            mostrar("Monto invalido: " + e.getMessage());
            mostrar("");
            return;
        }

        ReglaDescuento regla = (ReglaDescuento) cmbReglas.getSelectedItem();
        ResultadoDescuento r = servicio.aplicar(subtotal, regla);

        mostrar("Promocion      : " + r.regla());
        mostrar("Subtotal       : $" + pesos(r.subtotal()));
        mostrar("Descuento      : $" + pesos(r.descuento())
                + "  (" + String.format("%.1f", r.porcentajeEfectivo()) + "%)");
        mostrar("Total a pagar  : $" + pesos(r.total()));

        lblTotal.setText("Total a pagar: $" + pesos(r.total()));
        guardarVenta(r);
        mostrar("");
    }

    private void guardarVenta(ResultadoDescuento resultado) {
        if (!baseDisponible) {
            mostrar("(sin base de datos, venta no guardada)");
            return;
        }
        try {
            int id = ventaDao.guardar(resultado);
            mostrar("Venta guardada con el numero " + id);
        } catch (SQLException e) {
            mostrar("No se pudo guardar la venta: " + e.getMessage());
        }
    }

    private void nuevaVenta() {
        carrito.vaciar();
        txtMonto.setText("0");
        txtSalida.setText("");
        lblTotal.setText("Total a pagar: -");
    }

    private void mostrarHistorial() {
        try {
            List<VentaRegistrada> ventas = ventaDao.listar();
            mostrar("=== Historial de ventas (" + ventas.size() + ") ===");
            for (VentaRegistrada v : ventas) {
                mostrar(String.format("#%d  %s  subtotal $%s  descuento $%s  total $%s",
                        v.id(), v.fecha(), pesos(v.subtotal()), pesos(v.descuento()), pesos(v.total())));
            }
            mostrar("Ahorro acumulado de los clientes: $" + pesos(ventaDao.totalAhorrado()));

            Path archivo = Path.of("ventas_libreria.csv");
            exportador.exportar(ventas, archivo);
            mostrar("Historial exportado a " + archivo.toAbsolutePath());
            mostrar("");
        } catch (SQLException e) {
            mostrar("No se pudo leer el historial: " + e.getMessage());
        } catch (IOException e) {
            mostrar("No se pudo escribir el CSV: " + e.getMessage());
        }
    }

  

    private void actualizarMonto() {
        txtMonto.setText(String.format("%.0f", carrito.subtotal()));
    }

    private String pesos(double valor) {
        return String.format("%,.0f", valor);
    }

    private void mostrar(String texto) {
        txtSalida.append(texto + System.lineSeparator());
        txtSalida.setCaretPosition(txtSalida.getDocument().getLength());
    }
}
