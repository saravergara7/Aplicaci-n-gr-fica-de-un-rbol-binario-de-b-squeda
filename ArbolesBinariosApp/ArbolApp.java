package ArbolesBinariosApp;

import javax.swing.*;
import java.awt.*;
import java.util.*;

public class ArbolApp extends JFrame {

    class Nodo {
        int valor;
        Nodo izq, der;

        Nodo(int v) {
            valor = v;
        }
    }

    Nodo raiz = null;
    JTextArea logArea = new JTextArea();
    JPanel drawPanel;
    Nodo nodoResaltado = null;

    public ArbolApp() {

        setTitle("Arbol Binario de Busqueda");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // PANEL SUPERIOR (BOTONES)
        JPanel topPanel = new JPanel();
        JTextField input = new JTextField(5);

        JButton btnInsertar = new JButton("Insertar");
        JButton btnBuscar = new JButton("Buscar");
        JButton btnInorden = new JButton("Inorden");
        JButton btnPreorden = new JButton("Preorden");
        JButton btnPostorden = new JButton("Postorden");
        JButton btnNiveles = new JButton("Por niveles");
        JButton btnMostrar = new JButton("Mostrar Árbol");

        topPanel.add(new JLabel("Valor:"));
        topPanel.add(input);
        topPanel.add(btnInsertar);
        topPanel.add(btnBuscar);
        topPanel.add(btnInorden);
        topPanel.add(btnPreorden);
        topPanel.add(btnPostorden);
        topPanel.add(btnNiveles);
        topPanel.add(btnMostrar);

        add(topPanel, BorderLayout.NORTH);

        //PANEL DEL ÁRBOL 
        drawPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                // 🔥 CENTRADO AUTOMÁTICO
                dibujarArbol(g, raiz, getWidth() / 2 - 20, 40, getWidth() / 4);
            }
        };

        add(drawPanel, BorderLayout.CENTER);

        // EJECUCIÓN DEL ARBOL
        logArea.setEditable(false);
        JScrollPane scrollLog = new JScrollPane(logArea);
        scrollLog.setPreferredSize(new Dimension(900, 150));

        add(scrollLog, BorderLayout.SOUTH);

        //  BOTONES

        btnInsertar.addActionListener(e -> {
            try {
                int val = Integer.parseInt(input.getText());
                raiz = insertar(raiz, val);
                log("Insertado: " + val);
                drawPanel.repaint();
            } catch (Exception ex) {
                log("Error al insertar");
            }
        });

        btnBuscar.addActionListener(e -> {
            try {
                int val = Integer.parseInt(input.getText());
                nodoResaltado = null;
                boolean existe = buscar(raiz, val);
                log("Buscar " + val + ": " + existe);
                drawPanel.repaint();
            } catch (Exception ex) {
                log("Error en búsqueda");
            }
        });

        btnInorden.addActionListener(e -> {
            log("Recorrido Inorden:");
            nodoResaltado = null;
            inorden(raiz);
        });

        btnPreorden.addActionListener(e -> {
            log("Recorrido Preorden:");
            nodoResaltado = null;
            preorden(raiz);
        });

        btnPostorden.addActionListener(e -> {
            log("Recorrido Postorden:");
            nodoResaltado = null;
            postorden(raiz);
        });

        btnNiveles.addActionListener(e -> {
            log("Recorrido por niveles:");
            nodoResaltado = null;
            porNiveles(raiz);
        });

        btnMostrar.addActionListener(e -> drawPanel.repaint());
    }

    // INSERTAR
    public Nodo insertar(Nodo r, int val) {
        if (r == null) return new Nodo(val);

        if (val < r.valor)
            r.izq = insertar(r.izq, val);
        else if (val > r.valor)
            r.der = insertar(r.der, val);

        return r;
    }

    // BUSCAR
    public boolean buscar(Nodo r, int val) {
        if (r == null) return false;

        nodoResaltado = r;
        log("Comparando con " + r.valor);
        pausa();

        if (r.valor == val) return true;

        if (val < r.valor)
            return buscar(r.izq, val);
        else
            return buscar(r.der, val);
    }

    // INORDEN
    public void inorden(Nodo r) {
        if (r != null) {
            inorden(r.izq);
            nodoResaltado = r;
            log("Visita: " + r.valor);
            pausa();
            inorden(r.der);
        }
    }

    // PREORDEN
    public void preorden(Nodo r) {
        if (r != null) {
            nodoResaltado = r;
            log("Visita: " + r.valor);
            pausa();
            preorden(r.izq);
            preorden(r.der);
        }
    }

    // POSTORDEN
    public void postorden(Nodo r) {
        if (r != null) {
            postorden(r.izq);
            postorden(r.der);
            nodoResaltado = r;
            log("Visita: " + r.valor);
            pausa();
        }
    }

    // POR NIVELES
    public void porNiveles(Nodo r) {
        if (r == null) return;

        Queue<Nodo> cola = new LinkedList<>();
        cola.add(r);

        while (!cola.isEmpty()) {
            Nodo actual = cola.poll();

            nodoResaltado = actual;
            log("Visita: " + actual.valor);
            pausa();

            if (actual.izq != null) cola.add(actual.izq);
            if (actual.der != null) cola.add(actual.der);
        }
    }

    // PAUSA
    public void pausa() {
        try { Thread.sleep(350); } catch (Exception e) {}
        drawPanel.repaint();
    }

    // ÁRBOL
    public void dibujarArbol(Graphics g, Nodo r, int x, int y, int espacio) {
        if (r == null) return;

        if (r == nodoResaltado) {
            g.setColor(Color.RED);
            g.fillOval(x, y, 40, 40);
            g.setColor(Color.WHITE);
        } else {
            g.setColor(Color.BLACK);
            g.drawOval(x, y, 40, 40);
        }

        g.drawString("" + r.valor, x + 15, y + 25);
        g.setColor(Color.BLACK);

        if (r.izq != null) {
            g.drawLine(x + 20, y + 40, x - espacio + 20, y + 80);
            dibujarArbol(g, r.izq, x - espacio, y + 80, espacio / 2);
        }

        if (r.der != null) {
            g.drawLine(x + 20, y + 40, x + espacio + 20, y + 80);
            dibujarArbol(g, r.der, x + espacio, y + 80, espacio / 2);
        }
    }

    public void log(String msg) {
        logArea.append(msg + "\n");
    }

    public static void main(String[] args) {
        new ArbolApp().setVisible(true);
    }
}
