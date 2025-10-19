//Para el diseno
import javax.swing.*;
//Para los eventos
import javax.swing.event.*;
//i
import java.awt.*;
import java.awt.event.*;


public class Licencia extends JFrame implements ChangeListener, ActionListener {
    private JLabel label1, label2;
    private JCheckBox check1;
    private JButton btn1, btn2;
    private JScrollPane scrollpane1;
    private JTextArea textarea1;
    String nombre;

    public Licencia() {
        setLayout(null);
        //Eliminar la ejecución de segundo plano
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("Licencia de uso");

        //Agregar icono
        setIconImage(new ImageIcon(getClass().getResource("img/logo.png")).getImage());
        Bienvenida ventanaBienvenida = new Bienvenida();
        nombre = ventanaBienvenida.texto;

        //
        label1 = new JLabel("TÉRMINOS Y CONDICIONES");
        label1.setBounds(215,5,200,30);
        label1.setFont(new Font("Andale Mono", 1, 14));
        label1.setForeground(new Color(0,0,0));
        add(label1);

        //
        textarea1 = new JTextArea();
        //No se puede editar el jtxtarea
        textarea1.setEditable(false);
        textarea1.setFont( new Font("Andale Mono",0,9));
        textarea1.setText("\n\n          TÉRMINOS Y CONDICIONES" +
                    "\n\n            A.  PROHIBIDA SU VENTA O DISTRIBUCIÓN SIN AUTORIZACIÓN DE MIKAPP COMPANY." +
                    "\n            B.  PROHIBIDA LA ALTERACIÓN DEL CÓDIGO FUENTE O DISEÑO DE LAS INTERFACES GRÁFICAS." +
                    "\n            C.  MIKAPP COMPANY NO SE HACE RESPONSABLE DEL MAL USO DE ESTE SOFTWARE." +
                    "\n\n          LOS ACUERDOS LEGALES EXPUESTOS ACONTINUACIÓN RIGEN EL USO QUE USTED HAGA DE ESTE SOFTWARE" +
                    "\n          (MIKAPP COMPANY y EL AUTOR MIGUEL), NO SE RESPONSABILIZAN DEL USO QUE USTED" + 
                    "\n          HAGA CON ESTE SOFTWARE Y SUS SERVICIOS. PARA ACEPTAR ESTOS TERMINOS HAGA CLIC EN (ACEPTO)" +
                    "\n          SI USTED NO ACEPTA ESTOS TERMINOS, HAGA CLIC EN (NO ACEPTO) Y NO UTILICE ESTE SOFTWARE." + 
                    "\n\n          PARA MAYOR INFORMACIÓN SOBRE NUESTROS PRODUCTOS O SERVICIOS, POR FAVOR VISITE" + 
                    "\n          https://github.com/MikyApp");
        //Agregamos el scroll al txtarea1
        scrollpane1 = new JScrollPane(textarea1);
        //damos dimensiones al scrolpane1
        scrollpane1.setBounds(10,40,575,200);
        //agregamos el scrollpane
        add(scrollpane1);

        //
        check1 = new JCheckBox("Yo "+nombre+" Acepto");
        check1.setBounds(10,255,300,30);
        check1.addChangeListener(this);
        add(check1);

        //
        btn1 = new JButton("Continuar");
        btn1.setBounds(10,290,100,30);
        btn1.addActionListener(this);
        //desactivar el botn
        btn1.setEnabled(false);
        add(btn1);

        //
        btn2 = new JButton("No acepto");
        btn2.setBounds(120,290,100,30);
        btn2.addActionListener(this);
        btn2.setEnabled(true);
        add(btn2);

        //Agregar una imagen el label
        ImageIcon imagen = new ImageIcon("img/mik-rojo.png");
        label2 = new JLabel(imagen);
        label2.setBounds(315,135,300,300);
        add(label2);

    }

    public void stateChanged(ChangeEvent e) {
        if (check1.isSelected()){
            btn1.setEnabled(true);
            btn2.setEnabled(false);
        } else {
            btn1.setEnabled(false);
            btn2.setEnabled(true);
        }
    }


    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == btn1) {
            Principal ventanaPrincipal = new Principal();
            ventanaPrincipal.setBounds(0,0,640,535);
            ventanaPrincipal.setVisible(true);
            ventanaPrincipal.setResizable(false);
            ventanaPrincipal.setLocationRelativeTo(null);

            this.setVisible(false);
        }

        if(e.getSource() == btn2) {
            Bienvenida bienvenida = new Bienvenida();
            bienvenida.setBounds(0,0,400,600);
            bienvenida.setVisible(true);
            bienvenida.setResizable(false);
            bienvenida.setLocationRelativeTo(null);

            this.setVisible(false);
        }
    }

    public static void main(String[] args) {
        Licencia licencia = new Licencia();
        
        licencia.setBounds(0,0,600,360);
        licencia.setVisible(true);
        licencia.setResizable(false);
        licencia.setLocationRelativeTo(null);
    }
}
