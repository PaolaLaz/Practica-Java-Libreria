package Lazcano;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import static javax.swing.JFrame.EXIT_ON_CLOSE;


public class FormVentana extends JFrame {

    int index = 0;
    Entidad[] productos;
    JRadioButton res1, res2;
    ButtonGroup grupoB;
    public FormVentana() {
        Entidad tr = new Entidad();
        Archivo flie = new Archivo();

        productos = new Entidad[10];

        Archivo admin = new Archivo();
        index = admin.ArchivoAArreglo("MiBD", productos, index);
     
        this.setSize(600, 500);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setTitle("Libreria");
        this.setLayout(null);

        JLabel lblID;
        lblID = new JLabel();
        lblID.setText("ID Libro");
        lblID.setBounds(10, 10, 100, 25);

        JLabel lblNombre;
        lblNombre = new JLabel();
        lblNombre.setText("Título");
        lblNombre.setBounds(10, 50, 100, 25);
        
        JLabel lblHorario;
        lblHorario = new JLabel();
        lblHorario = new JLabel("Año");
        lblHorario.setBounds(10, 90, 125, 25);
        
        JLabel lblDia;
        lblDia = new JLabel();
        lblDia = new JLabel("Autor");
        lblDia.setBounds(10, 130, 125, 25);
      
        /*JLabel lblPrecio;
        lblPrecio = new JLabel();
        lblPrecio.setText("Precio");
        lblPrecio.setBounds(10, 170, 100, 25);
        
        JLabel lblDescripcion;
        lblDescripcion = new JLabel();
        lblDescripcion.setText("Descripción");
        lblDescripcion.setBounds(10, 210, 100, 25);*/
        
        grupoB = new ButtonGroup();
        res1 = new JRadioButton();
        res1.setText("Libre");
        res1.setBounds(10, 250, 120, 25);
        
        res2 = new JRadioButton();
        res2.setText("Prestamo");
        res2.setBounds(10, 280, 120, 25);
        
        JLabel lblDis;
        lblDis = new JLabel();
        lblDis.setText("");
        lblDis.setBounds(150, 265, 100, 25);       

        JTextField txtID;
        txtID = new JTextField();
        txtID.setText("");
        txtID.setBounds(150, 10, 100, 25);
        
        JTextField txtNombre;
        txtNombre = new JTextField();
        txtNombre.setText("");
        txtNombre.setBounds(150, 50, 100, 25);
        
        JTextField txtHorario;
        txtHorario = new JTextField();
        txtHorario.setText("");
        txtHorario.setBounds(150, 90, 100, 25);
        
        JTextField txtDia;
        txtDia = new JTextField();
        txtDia.setText("");
        txtDia.setBounds(150, 130, 100, 25);
        
        /*JTextField txtPrecio;
        txtPrecio = new JTextField();
        txtPrecio.setText("");
        txtPrecio.setBounds(150, 170, 100, 25);
        
        JTextField txtDescripcion;
        txtDescripcion = new JTextField();
        txtDescripcion.setText("");
        txtDescripcion.setBounds(150, 210, 100, 25);*/

        JButton btnAgregar;
        btnAgregar = new JButton();
        btnAgregar.setText("Agregar");
        btnAgregar.setBounds(280, 50, 100, 25);
        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               Entidad Agregar = new Entidad();
                Agregar.setId(txtID.getText());
                Agregar.setNombre(txtNombre.getText());
                Agregar.setAño(Integer.parseInt(txtHorario.getText()));
                Agregar.setAutor(txtDia.getText());              
                //Agregar.setCosto(Integer.parseInt(txtPrecio.getText()));
                //Agregar.setDescripcion(txtDescripcion.getText());
                if(res1.isSelected()){
                    Agregar.setDisponibilidad(res1.getText());
                    lblDis.setText("Disponible");
                }if(res2.isSelected()){
                    Agregar.setDisponibilidad(res2.getText());
                    lblDis.setText("No Disponible");
                }
                
                
                if(txtID.getText().isEmpty() || txtNombre.getText().isEmpty() || txtHorario.getText().isEmpty() || txtDia.getText().isEmpty() || /*txtPrecio.getText().isEmpty() || txtDescripcion.getText().isEmpty() ||*/lblDis.getText().isEmpty()){
                JOptionPane.showMessageDialog(rootPane, "No debe dejar campos vacios");
                   }
                   else{     
                JOptionPane.showMessageDialog(rootPane, "Agregado exitosamente");
                Trabajo tra1 = new Trabajo();
                index = tra1.Agregar(index, productos, Agregar);
            }
            }
        });

        JButton btnBuscar;
        btnBuscar = new JButton();
        btnBuscar.setText("Buscar");
        btnBuscar.setBounds(280, 10, 100, 25);
        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String ncb = txtID.getText();
                Trabajo tra1 = new Trabajo();
                int pos = tra1.BuscarProductoXID(productos, ncb, index);

                if (pos == -1) {
                    JOptionPane.showMessageDialog(rootPane, "No se encontro la producto");
                } else {
                    JOptionPane.showMessageDialog(rootPane, "Producto encontrado exitosamente");
                    txtNombre.setText(productos[pos].getNombre());
                    txtHorario.setText(String.valueOf(productos[pos].getAño()));
                    txtDia.setText(productos[pos].getAutor());
                    //txtPrecio.setText(String.valueOf(productos[pos].getCosto()));
                    //txtDescripcion.setText(productos[pos].getDescripcion());
                    lblDis.setText(productos[pos].getDisponibilidad());

                }
            }
        });

        JButton btnEliminar;
        btnEliminar = new JButton();
        btnEliminar.setText("Eliminar");
        btnEliminar.setBounds(400, 10, 100, 25);
        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Entidad Eliminar = new Entidad();
                Eliminar.setId(txtID.getText());

                Trabajo t1 = new Trabajo();
                int res = t1.Eliminar(productos, index, Eliminar);

                if (res == -1) {
                    JOptionPane.showMessageDialog(rootPane, "No se encontro el producto");
                } else {
                    JOptionPane.showMessageDialog(rootPane, "Producto eliminado");
                    index = res;
                    txtID.setText("");
                    txtNombre.setText("");
                    txtHorario.setText("");
                    txtDia.setText("");
                    //txtPrecio.setText("");
                    //txtDescripcion.setText("");
                    lblDis.setText("");
                }
            }
        });

        JButton btnActualizar;
        btnActualizar = new JButton();
        btnActualizar.setText("Actualizar");
        btnActualizar.setBounds(400, 50, 100, 25);
        btnActualizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                Entidad Actualizar = new Entidad();
                Actualizar.setId(txtID.getText());
                Actualizar.setNombre(txtNombre.getText());
                Actualizar.setAño(Integer.parseInt(txtHorario.getText()));
                Actualizar.setAutor(txtDia.getText());
                //Actualizar.setCosto(Double.parseDouble(txtPrecio.getText()));
                //Actualizar.setDescripcion(txtDescripcion.getText());
                if(res1.isSelected()){
                   Actualizar.setDisponibilidad(res1.getText());
                    lblDis.setText("Disponible");
                }if(res2.isSelected()){
                    Actualizar.setDisponibilidad(res2.getText());
                    lblDis.setText("No Disponible");
                }

                Trabajo t1 = new Trabajo();
                int res = t1.Actualizar(productos, index, Actualizar);

                if (txtID.getText().isEmpty() || txtNombre.getText().isEmpty() || txtHorario.getText().isEmpty() || txtDia.getText().isEmpty() || /*txtPrecio.getText().isEmpty() || txtDescripcion.getText().isEmpty()||*/lblDis.getText().isEmpty()) {
                        JOptionPane.showMessageDialog(rootPane, "No debe dejar campos vacios");
                    }else if(res == -100) {
                        JOptionPane.showMessageDialog(rootPane, "No se encontró el producto");
                    }else {
                        JOptionPane.showMessageDialog(rootPane, "Actualización exitosa");
                    }
            }
        });
        
     
        JButton btnReporte;
        btnReporte = new JButton();
        btnReporte.setText("Reporte Lib");
        btnReporte.setBounds(335, 160, 130, 25);
        btnReporte.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                Archivo arch = new Archivo();        
                arch.ArregloAAcrhivo(productos, index, "MiBD.txt");
                JOptionPane.showMessageDialog(rootPane, "Reporte generado\nRevisa carpeta");
            }
        });

        //Paso 4: Agregar control a el JFrame
        this.add(lblID);
        this.add(lblNombre);
        this.add(lblHorario);
        this.add(lblDia);
        //this.add(lblPrecio);
        //this.add(lblDescripcion);
        this.add(lblDis);
        
        this.add(txtID);
        this.add(txtNombre);
        this.add(txtHorario);
        this.add(txtDia);
        //this.add(txtPrecio);
        //this.add(txtDescripcion);
        
        this.add(res1);
        this.add(res2);
        this.grupoB.add(res1);
        this.grupoB.add(res2);
        
        this.add(btnAgregar);
        this.add(btnActualizar);
        this.add(btnBuscar);
       /* this.add(btnVender);*/
        this.add(btnEliminar);
        this.add(btnReporte);
        this.setVisible(true);

    }
}