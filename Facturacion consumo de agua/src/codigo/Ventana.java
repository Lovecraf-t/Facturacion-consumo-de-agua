package codigo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
/**
 *
 * @author jojo
 */
public class Ventana extends JFrame {
    private JLabel nombre, tipo, consumo;
    private JTextField campoNombre, campoTipo, campoConsumo;
    private JButton agregar, borrar;
    private JTextArea area;
    
    public Ventana(){
        super("AguaCentro");
        this.setSize(300,400);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        setLayout(null);
        
        nombre = new JLabel("Nombre: ");
        nombre.setBounds(30, 30, 70, 30);
        add(nombre);
        
        tipo = new JLabel("Tipo: ");
        tipo.setBounds(30, 60, 70, 30);
        add(tipo);
        
        consumo = new JLabel("Consumo: ");
        consumo.setBounds(30, 90, 70, 30);
        add(consumo);
        
        campoNombre = new JTextField();
        campoNombre.setBounds(90, 35, 100, 20);
        add(campoNombre);
        
        campoTipo = new JTextField();
        campoTipo.setBounds(90, 65, 100, 20);
        add(campoTipo);
        
        campoConsumo = new JTextField();
        campoConsumo.setBounds(90, 95, 100, 20);
        add(campoConsumo);
        
        agregar = new JButton("Agergar");
        agregar.setBounds(30, 125, 90, 30);
        add(agregar);
        DecimalFormat f = new DecimalFormat("#0.00;#-0.00");
        agregar.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                String tipo = campoTipo.getText();
                double consumo = Double.parseDouble(campoConsumo.getText());
                double pago;
                if (tipo.equals("r")){
                    if(consumo<=80){
                        pago = 1;
                    }
                    else{
                        double restante = consumo - 80;
                        pago = (restante * 0.5);
                    }
                    String linea = String.format("%-15s %-10s %s$", campoNombre.getText(), "Pago:",f.format(pago));
                    area.append("\n"+linea);
                }
                if(tipo.equals("c")){
                    if(consumo<=300){
                        pago = 3;
                    }
                    else{
                        double restante2 = consumo - 300;
                        pago = (restante2 * 1.5);
                    }
                    String linea = String.format("%-15s %-10s %s$", campoNombre.getText(), "Pago:",f.format(pago));
                    area.append("\n"+linea);
                }
            }
        });
        borrar = new JButton("Borrar");
        borrar.setBounds(120, 125, 90, 30);
        add(borrar);
        borrar.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                campoNombre.setText("");
                campoTipo.setText("");
                campoConsumo.setText("");
                area.setText("Clientes");
            }
        });
        area = new JTextArea("Clientes");
        area.setBounds(5, 170, 270, 200);
        add(area);
        area.setEditable(false);
        
        campoNombre.addFocusListener(new Foco());
        campoTipo.addFocusListener(new Foco());
        campoConsumo.addFocusListener(new Foco());
        
        asignarFocus(campoNombre, campoTipo);
        asignarFocus(campoTipo, campoConsumo);
    }
    public void asignarFocus(JTextField j1, JTextField j2){
        j1.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                j2.requestFocus();
            }
        });
        
    }
}
