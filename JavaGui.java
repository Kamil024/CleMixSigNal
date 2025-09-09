import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JavaGui extends JFrame {
    GridBagLayout layout;
    Container container;

    JButton inverting, noninverting, differential, integrator, cvc, vcc;
    JLabel text;
    public JavaGui(String tittle){
        this.setTitle(tittle);

        text = new JLabel("Select Problem");


        inverting = new JButton("Inverting");
        noninverting = new JButton("Non-Inverting");
        differential = new JButton("Differential");
        integrator = new JButton("Integrator");
        cvc = new JButton("Current to Voltage Converter");
        vcc = new JButton("Voltage to Current Converter");


        layout = new GridBagLayout();
        container = this.getContentPane();
        container.setLayout(layout);


        //BG color
        container.setBackground(new Color(0, 0, 64));

        //text color
        text.setForeground(Color.WHITE);

        //font
        Font bigFont = new Font("Arial", Font.PLAIN, 16);

        text.setFont(bigFont);

        //color buttons
        Color navyLight = new Color(0, 0, 180);
        Color whiteText = Color.WHITE;

        inverting.setBackground(navyLight);
        inverting.setForeground(whiteText);

        noninverting.setBackground(navyLight);
        noninverting.setForeground(whiteText);

        differential.setBackground(navyLight);
        differential.setForeground(whiteText);

        integrator.setBackground(navyLight);
        integrator.setForeground(whiteText);

        cvc.setBackground(navyLight);
        cvc.setForeground(whiteText);

        vcc.setBackground(navyLight);
        vcc.setForeground(whiteText);

        addtoCon(text,0,0,1,1);
        addtoCon(inverting,0,1,1,1);
        addtoCon(noninverting,0,2,1,1);
        addtoCon(differential,0,3,1,1);
        addtoCon(integrator,0,4,1,1);
        addtoCon(cvc,0,5,1,1);
        addtoCon(vcc,0,6,1,1);

        inverting.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JTextField r1Field = new JTextField();
                JTextField r2Field = new JTextField();

                Object[] message = {
                        "Enter r1:", r1Field,
                        "Enter r2:", r2Field
                };

                int option = JOptionPane.showConfirmDialog(
                        null, message, "Enter Values", JOptionPane.OK_CANCEL_OPTION);

                if (option == JOptionPane.OK_OPTION) {
                    String r1 = r1Field.getText();
                    String r2 = r2Field.getText();

                    System.out.println("r1: " + r1);
                    System.out.println("r2: " + r2);
                }
            }
        });

        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        //Only Jayson
        noninverting.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JTextField voField = new JTextField();
                JTextField r1Field = new JTextField();
                JTextField rfField = new JTextField();
                JTextField vccField = new JTextField();

                Object[] message = {
                        "Enter Vo: ", voField,
                        "Enter R1:", r1Field,
                        "Enter RF:", rfField,
                        "Enter Vi: ", vccField
                };

                int option = JOptionPane.showConfirmDialog(
                        null, message, "Enter Values", JOptionPane.OK_CANCEL_OPTION);

                if (option == JOptionPane.OK_OPTION) {
                    String r1 = r1Field.getText();
                    String rf = rfField.getText();

                    System.out.println("r1: " + r1);
                    System.out.println("r2: " + rf);
                }
            }
        });

        integrator.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JTextField ViField = new JTextField();
                JTextField rField = new JTextField();
                JTextField cField = new JTextField();
                JTextField tField = new JTextField();

                Object[] message = {
                        "Enter Vi:", ViField,
                        "Enter R: ", rField,
                        "Enter C: ", cField,
                        "Enter t: ", tField
                };

                int option = JOptionPane.showConfirmDialog(
                        null, message, "Enter Values", JOptionPane.OK_CANCEL_OPTION);

                if (option == JOptionPane.OK_OPTION) {
                    String r1 = ViField.getText();
                    String r2 = cField.getText();

                    System.out.println("r1: " + r1);
                    System.out.println("r2: " + r2);
                }
            }
        });
//////////////////////////////////////////////////////////////////////////////////////////////////////




        this.setVisible(true);
        this.pack();

        this.setResizable(false);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);



    }


    public void addtoCon(Component component, int gridx, int gridy, int gridwidth, int gridheight) {
        GridBagConstraints gridBagConstraints = new GridBagConstraints();

        gridBagConstraints.gridx = gridx;
        gridBagConstraints.gridy = gridy;
        gridBagConstraints.gridwidth = gridwidth;
        gridBagConstraints.gridheight = gridheight;
        gridBagConstraints.fill = GridBagConstraints.BOTH;
        gridBagConstraints.insets = new Insets(5, 5, 5, 5);

        container.add(component, gridBagConstraints);
    }
}