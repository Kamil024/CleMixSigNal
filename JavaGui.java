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
        JComboBox<String> r1Unit = new JComboBox<>(new String[]{"Ω", "kΩ"});
        JTextField rfField = new JTextField();
        JComboBox<String> rfUnit = new JComboBox<>(new String[]{"Ω", "kΩ"});
        JTextField viField = new JTextField();
        JComboBox<String> viUnit = new JComboBox<>(new String[]{"V", "mV"});

        Object[] message = {
                "Enter R1:", r1Field, r1Unit,
                "Enter Rf:", rfField, rfUnit,
                "Enter Vi:", viField, viUnit
        };

        int option = JOptionPane.showConfirmDialog(
                null, message, "Enter Values", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            try {
                double r1 = Double.parseDouble(r1Field.getText());
                double rf = Double.parseDouble(rfField.getText());
                double vi = Double.parseDouble(viField.getText());

                if (r1Unit.getSelectedItem().equals("kΩ")) r1 *= 1000;
                if (rfUnit.getSelectedItem().equals("kΩ")) rf *= 1000;

                String selectedViUnit = (String) viUnit.getSelectedItem();

                double viVolts = vi;
                if (selectedViUnit.equals("mV")) viVolts = vi / 1000.0;

                double voVolts = -(rf / r1) * viVolts;

                double voFinal = voVolts;
                String voUnit = "V";
                if (selectedViUnit.equals("mV")) {
                    voFinal = voVolts * 1000.0;
                    voUnit = "mV";
                }

                String formattedVo = String.format("%.2f %s", voFinal, voUnit);

                JOptionPane.showMessageDialog(null,
                        "The output voltage (Vo) is: " + formattedVo,
                        "Result", JOptionPane.INFORMATION_MESSAGE);

                // Ask if user wants voltage gain
                int computeGain = JOptionPane.showConfirmDialog(
                        null, "Do you want to compute the Voltage Gain?",
                        "Next Step", JOptionPane.YES_NO_OPTION);

                if (computeGain == JOptionPane.YES_OPTION) {
                    double gain = Math.abs(rf / r1); // absolute value
                    String formattedGain = String.format("Voltage Gain (Av): %.2f", gain);
                    JOptionPane.showMessageDialog(null, formattedGain,
                            "Voltage Gain", JOptionPane.INFORMATION_MESSAGE);
                }

                int computeMore = JOptionPane.showConfirmDialog(
                        null, "Do you want to compute Power and Current?",
                        "Next Step", JOptionPane.YES_NO_OPTION);

                if (computeMore == JOptionPane.YES_OPTION) {
                    JTextField rlField = new JTextField();
                    JComboBox<String> rlUnit = new JComboBox<>(new String[]{"Ω", "kΩ"});

                    Object[] message2 = {
                            "Enter Load Resistance (RL):", rlField, rlUnit
                    };

                    int option2 = JOptionPane.showConfirmDialog(
                            null, message2, "Power & Current", JOptionPane.OK_CANCEL_OPTION);

                    if (option2 == JOptionPane.OK_OPTION) {
                        try {
                            double rl = Double.parseDouble(rlField.getText());
                            if (rlUnit.getSelectedItem().equals("kΩ")) rl *= 1000;

                            double current = voVolts / rl;   // A
                            double power = voVolts * current; // W

                            String currentStr;
                            if (Math.abs(current) >= 1) {
                                currentStr = String.format("%.2f A", current);
                            } else if (Math.abs(current) >= 1e-3) {
                                currentStr = String.format("%.2f mA", current * 1e3);
                            } else {
                                currentStr = String.format("%.2f µA", current * 1e6);
                            }

                            String powerStr;
                            if (Math.abs(power) >= 1) {
                                powerStr = String.format("%.2f W", power);
                            } else if (Math.abs(power) >= 1e-3) {
                                powerStr = String.format("%.2f mW", power * 1e3);
                            } else {
                                powerStr = String.format("%.2f µW", power * 1e6);
                            }

                            String result = "Current (I): " + currentStr + "\nPower (P): " + powerStr;

                            JOptionPane.showMessageDialog(null, result,
                                    "Results", JOptionPane.INFORMATION_MESSAGE);

                        } catch (NumberFormatException ex) {
                            JOptionPane.showMessageDialog(null,
                                    "Please enter a valid numeric value for RL.",
                                    "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null,
                        "Please enter valid numeric values.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
});

vcc.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String[] choices = {
                        "Calculate Io (Output Current)",
                        "Calculate Rf (Feedback Resistor)",
                        "Calculate Vin (Input Voltage)"
                };

                String selection = (String) JOptionPane.showInputDialog(
                        null,
                        "What do you want to calculate?",
                        "Voltage to Current Converter",
                        JOptionPane.PLAIN_MESSAGE, // no icon
                        null,
                        choices,
                        choices[0]);

                if (selection == null) return; // Cancel pressed

                // --- Calculate Io ---
                if (selection.equals(choices[0])) {
                    JTextField vinField = new JTextField();
                    JComboBox<String> vinUnit = new JComboBox<>(new String[]{"V", "mV"});
                    JTextField rfField = new JTextField();
                    JComboBox<String> rfUnit = new JComboBox<>(new String[]{"Ω", "kΩ"});

                    Object[] message = {
                            "Enter Vin:", vinField, vinUnit,
                            "Enter Rf:", rfField, rfUnit
                    };

                    int option = JOptionPane.showConfirmDialog(
                            null, message, "Calculate Io", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                    if (option == JOptionPane.OK_OPTION) {
                        try {
                            double vin = Double.parseDouble(vinField.getText());
                            double rf = Double.parseDouble(rfField.getText());

                            if (vinUnit.getSelectedItem().equals("mV")) vin /= 1000.0;
                            if (rfUnit.getSelectedItem().equals("kΩ")) rf *= 1000;

                            double io = vin / rf;

                            String ioStr;
                            if (Math.abs(io) >= 1) {
                                ioStr = String.format("%.2f A", io);
                            } else if (Math.abs(io) >= 1e-3) {
                                ioStr = String.format("%.2f mA", io * 1e3);
                            } else {
                                ioStr = String.format("%.2f µA", io * 1e6);
                            }

                            JOptionPane.showMessageDialog(
                                    null, "The output current (Io) is: " + ioStr,
                                    "Result", JOptionPane.PLAIN_MESSAGE);

                        } catch (NumberFormatException ex) {
                            JOptionPane.showMessageDialog(
                                    null, "Please enter valid numeric values.",
                                    "Error", JOptionPane.PLAIN_MESSAGE);
                        }
                    }
                }

                // --- Calculate Rf ---
                else if (selection.equals(choices[1])) {
                    JTextField vinField = new JTextField();
                    JComboBox<String> vinUnit = new JComboBox<>(new String[]{"V", "mV"});
                    JTextField ioField = new JTextField();
                    JComboBox<String> ioUnit = new JComboBox<>(new String[]{"A", "mA", "µA"});

                    Object[] message = {
                            "Enter Vin:", vinField, vinUnit,
                            "Enter Io:", ioField, ioUnit
                    };

                    int option = JOptionPane.showConfirmDialog(
                            null, message, "Calculate Rf", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                    if (option == JOptionPane.OK_OPTION) {
                        try {
                            double vin = Double.parseDouble(vinField.getText());
                            double io = Double.parseDouble(ioField.getText());

                            if (vinUnit.getSelectedItem().equals("mV")) vin /= 1000.0;
                            if (ioUnit.getSelectedItem().equals("mA")) io /= 1000.0;
                            if (ioUnit.getSelectedItem().equals("µA")) io /= 1e6;

                            double rf = vin / io;

                            String rfStr;
                            if (rf >= 1000) {
                                rfStr = String.format("%.2f kΩ", rf / 1000.0);
                            } else {
                                rfStr = String.format("%.2f Ω", rf);
                            }

                            JOptionPane.showMessageDialog(
                                    null, "The feedback resistor (Rf) is: " + rfStr,
                                    "Result", JOptionPane.PLAIN_MESSAGE);

                        } catch (NumberFormatException ex) {
                            JOptionPane.showMessageDialog(
                                    null, "Please enter valid numeric values.",
                                    "Error", JOptionPane.PLAIN_MESSAGE);
                        }
                    }
                }

                // --- Calculate Vin ---
                else if (selection.equals(choices[2])) {
                    JTextField ioField = new JTextField();
                    JComboBox<String> ioUnit = new JComboBox<>(new String[]{"A", "mA", "µA"});
                    JTextField rfField = new JTextField();
                    JComboBox<String> rfUnit = new JComboBox<>(new String[]{"Ω", "kΩ"});

                    Object[] message = {
                            "Enter Io:", ioField, ioUnit,
                            "Enter Rf:", rfField, rfUnit
                    };

                    int option = JOptionPane.showConfirmDialog(
                            null, message, "Calculate Vin", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                    if (option == JOptionPane.OK_OPTION) {
                        try {
                            double io = Double.parseDouble(ioField.getText());
                            double rf = Double.parseDouble(rfField.getText());

                            if (ioUnit.getSelectedItem().equals("mA")) io /= 1000.0;
                            if (ioUnit.getSelectedItem().equals("µA")) io /= 1e6;
                            if (rfUnit.getSelectedItem().equals("kΩ")) rf *= 1000;

                            double vin = io * rf;

                            String vinStr;
                            if (Math.abs(vin) >= 1) {
                                vinStr = String.format("%.2f V", vin);
                            } else {
                                vinStr = String.format("%.2f mV", vin * 1000.0);
                            }

                            JOptionPane.showMessageDialog(
                                    null, "The input voltage (Vin) is: " + vinStr,
                                    "Result", JOptionPane.PLAIN_MESSAGE);

                        } catch (NumberFormatException ex) {
                            JOptionPane.showMessageDialog(
                                    null, "Please enter valid numeric values.",
                                    "Error", JOptionPane.PLAIN_MESSAGE);
                        }
                    }
                }
            }
        });

        //////////////////////////////////////////////////////////////////////////////////////////////////////
        /// Jayson - Non Inverting and Integrator Buttons
        // Non-Inverting Button Action
        noninverting.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        JTextField vinField = new JTextField();
        JComboBox<String> vinUnit = new JComboBox<>(new String[]{"V", "mV"});
        JTextField r1Field = new JTextField();
        JComboBox<String> r1Unit = new JComboBox<>(new String[]{"", "k", "M"});
        JTextField r2Field = new JTextField();
        JComboBox<String> r2Unit = new JComboBox<>(new String[]{"", "k", "M"});

        Object[] message = {
                "Enter Vin:", vinField, vinUnit,
                "Enter R1:", r1Field, r1Unit,
                "Enter RF:", r2Field, r2Unit
        };

        int option = JOptionPane.showConfirmDialog(
                null, message, "Non-Inverting Amplifier", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            try {
                double vin = Double.parseDouble(vinField.getText());
                String vinUnitStr = (String) vinUnit.getSelectedItem();
                boolean isMv = "mV".equals(vinUnitStr);
                if (isMv) vin *= 1e-3;

                System.out.println(vin);
                double r1 = Double.parseDouble(r1Field.getText());
                String r1UnitStr = (String) r1Unit.getSelectedItem();
                if ("k".equals(r1UnitStr)) r1 *= 1e3;
                else if ("M".equals(r1UnitStr)) r1 *= 1e6;

                double r2 = Double.parseDouble(r2Field.getText());
                String r2UnitStr = (String) r2Unit.getSelectedItem();
                if ("k".equals(r2UnitStr)) r2 *= 1e3;
                else if ("M".equals(r2UnitStr)) r2 *= 1e6;

                NonInverter nonInverter = new NonInverter();
                double vout = nonInverter.calculate(vin, r1, r2);

                // Output in the same unit as Vin
                if (isMv) {
                    JOptionPane.showMessageDialog(null, String.format("Output Voltage (Vout): %.3f mV", vout));
                } else {
                    JOptionPane.showMessageDialog(null, String.format("Output Voltage (Vout): %.6f V", vout));
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Invalid input. Please enter numbers.");
            }
        }
    }
});

        // Integrator Button Action
        integrator.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        JTextField vinField = new JTextField();
        JComboBox<String> vinUnit = new JComboBox<>(new String[]{"V", "mV"});
        JTextField rField = new JTextField();
        JComboBox<String> rUnit = new JComboBox<>(new String[]{"", "k", "M"});
        JTextField cField = new JTextField();
        JComboBox<String> cUnit = new JComboBox<>(new String[]{"", "u", "n", "p"});
        JTextField tField = new JTextField();
        JComboBox<String> tUnit = new JComboBox<>(new String[]{"s", "ms", "min", "hr"});
        JComboBox<String> outUnit = new JComboBox<>(new String[]{"V", "mV"});

        Object[] message = {
                "Enter Vin:", vinField, vinUnit,
                "Enter R:", rField, rUnit,
                "Enter C:", cField, cUnit,
                "Enter t:", tField, tUnit,
                "Output unit:", outUnit
        };

        int option = JOptionPane.showConfirmDialog(
                null, message, "Integrator", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            try {
                double vin = Double.parseDouble(vinField.getText());
                String vinUnitStr = (String) vinUnit.getSelectedItem();
                if ("mV".equals(vinUnitStr)) vin *= 1e-3;

                double r = Double.parseDouble(rField.getText());
                String rUnitStr = (String) rUnit.getSelectedItem();
                if ("k".equals(rUnitStr)) r *= 1e3;
                else if ("M".equals(rUnitStr)) r *= 1e6;

                double c = Double.parseDouble(cField.getText());
                String cUnitStr = (String) cUnit.getSelectedItem();
                if ("u".equals(cUnitStr)) c *= 1e-6;
                else if ("n".equals(cUnitStr)) c *= 1e-9;
                else if ("p".equals(cUnitStr)) c *= 1e-12;

                double t = Double.parseDouble(tField.getText());
                String tUnitStr = (String) tUnit.getSelectedItem();
                if ("ms".equals(tUnitStr)) t *= 1e-3;
                else if ("min".equals(tUnitStr)) t *= 60;
                else if ("hr".equals(tUnitStr)) t *= 3600;

                Integrator integratorCalc = new Integrator();
                double vout = integratorCalc.calculate(vin, r, c, t);

                String outUnitStr = (String) outUnit.getSelectedItem();
                if ("mV".equals(outUnitStr)) vout *= 1e3;

                JOptionPane.showMessageDialog(null, "Output Voltage (Vout): " + vout + " " + outUnitStr);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Invalid input. Please enter numbers.");
            }
        }
    }
});
    /////henry ni bois
        differential.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
        JTextField r1Field = new JTextField();
        JComboBox<String> r1Unit = new JComboBox<>(new String[]{"Ω", "kΩ"});
        JTextField rfField = new JTextField();
        JComboBox<String> rfUnit = new JComboBox<>(new String[]{"Ω", "kΩ"});
        JTextField v1Field = new JTextField();
        JComboBox<String> v1Unit = new JComboBox<>(new String[]{"V", "mV"});
        JTextField v2Field = new JTextField();
        JComboBox<String> v2Unit = new JComboBox<>(new String[]{"V", "mV"});

        Object[] message = {
                "Enter R1:", r1Field, r1Unit,
                "Enter Rf:", rfField, rfUnit,
                "Enter V1 (inverting):", v1Field, v1Unit,
                "Enter V2 (non-inverting):", v2Field, v2Unit
        };

        int option = JOptionPane.showConfirmDialog(
                null, message, "Differential Op-Amp Input", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (option == JOptionPane.OK_OPTION) {
            try {
                double r1 = Double.parseDouble(r1Field.getText());
                double rf = Double.parseDouble(rfField.getText());
                double v1 = Double.parseDouble(v1Field.getText());
                double v2 = Double.parseDouble(v2Field.getText());

                if (r1Unit.getSelectedItem().equals("kΩ")) r1 *= 1000;
                if (rfUnit.getSelectedItem().equals("kΩ")) rf *= 1000;

                // Convert V1
                double v1Volts = v1;
                if (v1Unit.getSelectedItem().equals("mV")) v1Volts = v1 / 1000.0;

                // Convert V2
                double v2Volts = v2;
                if (v2Unit.getSelectedItem().equals("mV")) v2Volts = v2 / 1000.0;

                // Differential op-amp formula
                double voVolts = (rf / r1) * (v2Volts - v1Volts);

                // Formatting result
                String voStr;
                if (Math.abs(voVolts) >= 1) {
                    voStr = String.format("%.2f V", voVolts);
                } else {
                    voStr = String.format("%.2f mV", voVolts * 1000);
                }

                JOptionPane.showMessageDialog(null,
                        "The output voltage (Vo) is: " + voStr,
                        "Result", JOptionPane.PLAIN_MESSAGE);

                // Compute gain option
                int computeGain = JOptionPane.showConfirmDialog(
                        null, "Do you want to compute the Differential Gain?",
                        "Next Step", JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE);

                if (computeGain == JOptionPane.YES_OPTION) {
                    double gain = rf / r1;
                    String formattedGain = String.format("Differential Gain (Ad): %.2f", gain);
                    JOptionPane.showMessageDialog(null, formattedGain,
                            "Differential Gain", JOptionPane.PLAIN_MESSAGE);
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null,
                        "Please enter valid numeric values.",
                        "Error", JOptionPane.PLAIN_MESSAGE);
            }
        }
    }
        });
        /// c to v ni sya
        cvc.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
        JTextField rfField = new JTextField();
        JComboBox<String> rfUnit = new JComboBox<>(new String[]{"Ω", "kΩ", "MΩ"});
        JTextField iField = new JTextField();
        JComboBox<String> iUnit = new JComboBox<>(new String[]{"A", "mA", "µA", "nA"});

        Object[] message = {
                "Enter Feedback Resistor (Rf):", rfField, rfUnit,
                "Enter Input Current (Iin):", iField, iUnit
        };

        int option = JOptionPane.showConfirmDialog(
                null, message, "Current-to-Voltage Converter", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (option == JOptionPane.OK_OPTION) {
            try {
                double rf = Double.parseDouble(rfField.getText());
                double iin = Double.parseDouble(iField.getText());

                // Convert Rf
                if (rfUnit.getSelectedItem().equals("kΩ")) rf *= 1e3;
                if (rfUnit.getSelectedItem().equals("MΩ")) rf *= 1e6;

                // Convert Current
                if (iUnit.getSelectedItem().equals("mA")) iin *= 1e-3;
                if (iUnit.getSelectedItem().equals("µA")) iin *= 1e-6;
                if (iUnit.getSelectedItem().equals("nA")) iin *= 1e-9;

                // Formula Vo = - Iin * Rf
                double vo = -iin * rf;

                // Format output voltage
                String voStr;
                if (Math.abs(vo) >= 1) {
                    voStr = String.format("%.2f V", vo);
                } else {
                    voStr = String.format("%.2f mV", vo * 1e3);
                }

                JOptionPane.showMessageDialog(null,
                        "The output voltage (Vo) is: " + voStr,
                        "Result", JOptionPane.PLAIN_MESSAGE);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null,
                        "Please enter valid numeric values.",
                        "Error", JOptionPane.PLAIN_MESSAGE);
            }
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