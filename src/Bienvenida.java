//  Disenar la ventana (label, textfield, etc)
import javax.swing.*;
//Activar eventos de un boton
import java.awt.event.*;
//
import java.awt.*;



public class Bienvenida extends JFrame implements ActionListener {
    
    private JLabel label1, label2, label3, label4;
    private JTextField textfiel;
    private JButton btn;
    //Para pasar varibles en otros archivos
    public static String texto;

    public Bienvenida() {
        setLayout(null);
        //Eliminar la ejecución de segundo plano
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setTitle("Bienvenido");

        //Poner el fondo de la ventana de color rojo
        getContentPane().setBackground(new Color(255,0,0));
        //Agregar una imagen en el icono
        setIconImage(new ImageIcon(getClass().getResource("img/logo.png")).getImage());

        //Agregar el logo en un label
        ImageIcon imagen = new ImageIcon("img/logo.png");
        label1 = new JLabel(imagen);
        label1.setBounds(40,15,300,150);
        add(label1);

        //
        label2 = new JLabel("Sistema de Control Vacacional");
        label2.setBounds(55,120, 300,50);
        //darle fuente (0: normal, negrita:1, 3: negrita y curiva) (18pixeles de tamano)
        label2.setFont(new Font("Andale Mono", 3, 18));
        //Darle color al texto
        label2.setForeground(new Color(255,255,255));
        add(label2);

        //
        label3 = new JLabel("Ingrese su nombre:");
        label3.setBounds(60,250,150,30);
        //Darle fuente tamano, 
        label3.setFont(new Font("Andale Mono", 1, 15));
        //Darle color al texto
        label3.setForeground(new Color(224,224,224));
        add(label3);

        //
        label4 = new JLabel("©2025 MikApp Company");
        label4.setBounds(115,500, 200,30);
        label4.setFont(new Font("Andale Mono", 1, 14));
        label4.setForeground(new Color(255,255,255));
        add(label4);

        //
        textfiel = new JTextField();
        textfiel.setBounds(60,280,270,40);
        textfiel.setFont(new Font("Andale Mono", 1,12));
        textfiel.setForeground(new Color(255,0,0));
        add(textfiel);

        //
        btn = new JButton("Ingresar");
        btn.setBounds(132, 335, 135,40);
        btn.setFont(new Font("Andale Mono",1, 15));
        btn.setForeground(new Color(255,0,0));
        add(btn);
        btn.addActionListener(this);
        

    }

    public void actionPerformed(ActionEvent e){
        if (e.getSource() == btn) {
            //Recuperar el texto de un txtfield
            //trim borrar los espacios al incio o final
            texto = textfiel.getText().trim();

            if(texto.equals("")) {
                JOptionPane.showMessageDialog(null, "Debes ingresar tu nombre.");
            } else {

                Licencia licencia = new Licencia();
                licencia.setBounds(0,0,600,360);
                licencia.setVisible(true);
                licencia.setResizable(false);
                licencia.setLocationRelativeTo(null);

                //Que no se vea la ventana de bienvenida
                this.setVisible(false);
            }
        }
    }

    public static void main(String[] args) {
        Bienvenida bienvenida = new Bienvenida();
        bienvenida.setBounds(0,0,400,600);
        bienvenida.setVisible(true);
        bienvenida.setResizable(false);
        bienvenida.setLocationRelativeTo(null);
    }
}
