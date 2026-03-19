import javax.swing.*;
import java.awt.*;

public class CalculatorGui {

    public CalculatorGui() {

        JFrame frame = new JFrame("Calculator");
        frame.setSize(300, 550);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        Color bg = new Color(18, 18, 18);
        Color panelBg = new Color(28, 28, 28);
        Color btnColor = new Color(50, 50, 50);
        Color opColor = new Color(255, 140, 0); // laranja
        Color textColor = Color.WHITE;

        frame.getContentPane().setBackground(bg);

        JTextField textField = new JTextField();
        textField.setFont(new Font("Arial", Font.BOLD, 24));
        textField.setBackground(bg);
        textField.setForeground(textColor);
        textField.setCaretColor(textColor);
        textField.setHorizontalAlignment(JTextField.RIGHT);

        frame.add(textField, BorderLayout.NORTH);

        final double[] num1 = new double[1];
        final String[] operation = new String[1];

        JTextArea historic = new JTextArea();
        historic.setEditable(false);
        historic.setBackground(bg);
        historic.setForeground(textColor);

        JScrollPane scroll = new JScrollPane(historic);
        scroll.setPreferredSize(new Dimension(300, 120));

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 4, 5, 5));
        panel.setBackground(panelBg);

        String[] buttons = {
                "7","8","9","/",
                "4","5","6","*",
                "1","2","3","-",
                "0",".","=","+",
                "C"
        };

        for (String text : buttons) {

            JButton btn = new JButton(text);

            btn.setFont(new Font("Arial", Font.BOLD, 16));
            btn.setForeground(textColor);
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createEmptyBorder());

            if ("+-*/=".contains(text)) {
                btn.setBackground(opColor);
            } else {
                btn.setBackground(btnColor);
            }

            btn.addActionListener(_ -> {
                try {

                    if ("0123456789.".contains(text)) {
                        textField.setText(textField.getText() + text);
                    }

                    else if ("+-*/".contains(text)) {
                        num1[0] = Double.parseDouble(textField.getText());
                        operation[0] = text;
                        textField.setText("");
                    }

                    else if (text.equals("=")) {
                        double num2 = Double.parseDouble(textField.getText());

                        double resultado = Calculator.calculator(num1[0], num2, operation[0]);

                        String conta = num1[0] + " " + operation[0] + " " + num2 + " = " + resultado;

                        historic.append(conta + "\n");
                        textField.setText(String.valueOf(resultado));
                    }

                    else if (text.equals("C")) {
                        textField.setText("");
                    }

                } catch (Exception ex) {
                    textField.setText("Error");
                }
            });

            panel.add(btn);
        }

        frame.add(panel, BorderLayout.CENTER);
        frame.add(scroll, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}