package simularDado;

import dado.Dado;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaSimulador extends JFrame {
    private Dado dado;
    private int[] resultados;
    private JTextArea areaResultado;
    private JButton btnLanzar;

    public VentanaSimulador() {
        setTitle("Simulación de Dado");
        setSize(350, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        dado = new Dado();
        resultados = new int[6];

        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(areaResultado);

        btnLanzar = new JButton("Lanzar 1000 veces");
        btnLanzar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                simular(1000); // Lanza 1000 veces
            }
        });
        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        add(btnLanzar, BorderLayout.SOUTH);
        setVisible(true);
    }

    public void simular(int lanzamientos) {
        for (int i = 0; i < lanzamientos; i++) {
            int tirada = dado.lanzarDado();
            switch (tirada) {
                case 1 -> resultados[0]++;
                case 2 -> resultados[1]++;
                case 3 -> resultados[2]++;
                case 4 -> resultados[3]++;
                case 5 -> resultados[4]++;
                case 6 -> resultados[5]++;
            }
        }
        mostrarResultado();
    }

    public void mostrarResultado() {
        StringBuilder sb = new StringBuilder();
        sb.append("Resultado con switch:\n");
        for (int i = 0; i < resultados.length; i++) {
            sb.append("Número ").append(i + 1)
                    .append(" salió ").append(resultados[i])
                    .append(" veces\n");
        }
        areaResultado.setText(sb.toString());
    }
}
