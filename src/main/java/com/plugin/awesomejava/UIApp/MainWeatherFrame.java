package com.plugin.awesomejava.UIApp;

import com.plugin.awesomejava.Forecast.FeedEntry;

import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import javax.swing.*;

public class MainWeatherFrame extends JFrame {

    private JLabel CurrentTempLabel;
    private JLabel LocationLabel;
    private JLabel DescriptionLabel;
    private JLabel HumidityLabel;
    private JLabel WindLabel;
    private JLabel PressureJLabel;
    private JLabel jLabel20;

    private Timer timer;
    private final FeedEntry entry;

    private int xMouse, yMouse;
    private static final int delay = 30000;

    public MainWeatherFrame(FeedEntry entry) {
        this.entry = entry;

        initComponents();
        InitTimer();

        String loc = entry.getLocation() == null ? "Visakhapatnam" : entry.getLocation();
String country = entry.getCountryCode() == null ? "IN" : entry.getCountryCode();
LocationLabel.setText(loc + ", " + country);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void initComponents() {

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        setSize(500, 300);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setBackground(new Color(40, 40, 40));
        panel.setLayout(new GridLayout(7, 1));

        LocationLabel = createLabel("Location");
        CurrentTempLabel = createLabel("20 °C");
        DescriptionLabel = createLabel("Mostly Cloudy");
        HumidityLabel = createLabel("Humidity: 60%");
        WindLabel = createLabel("Wind: 5 m/s");
        PressureJLabel = createLabel("Pressure: 1012 hPa");
        jLabel20 = createLabel("Time");

        panel.add(LocationLabel);
        panel.add(CurrentTempLabel);
        panel.add(DescriptionLabel);
        panel.add(HumidityLabel);
        panel.add(WindLabel);
        panel.add(PressureJLabel);
        panel.add(jLabel20);

        add(panel);

        // draggable window
        addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent evt) {
                xMouse = evt.getX();
                yMouse = evt.getY();
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent evt) {
                setLocation(evt.getXOnScreen() - xMouse, evt.getYOnScreen() - yMouse);
            }
        });
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.BOLD, 18));
        return label;
    }

    private void InitTimer() {
        timer = new Timer(delay, e -> updateTime());
        timer.start();
        updateTime();
    }

    private void updateTime() {
        Calendar cal = Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        jLabel20.setText("Time: " + sdf.format(cal.getTime()));
    }

    // ✅ FINAL CLEAN MAIN (NO JAVAFX, NO BLOCKUI)
    public static void main(String args[]) {
        EventQueue.invokeLater(() -> {
            FeedEntry entry = new FeedEntry();
            new MainWeatherFrame(entry);
        });
    }
}
