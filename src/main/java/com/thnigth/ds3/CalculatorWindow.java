package com.thnigth.ds3;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SwingConstants;
import javax.swing.SpinnerNumberModel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

public final class CalculatorWindow extends JFrame {
    private static final Color BACKGROUND = new Color(24, 27, 31);
    private static final Color SURFACE = new Color(36, 40, 45);
    private static final Color TEXT = new Color(238, 232, 216);
    private static final Color MUTED = new Color(166, 168, 164);
    private static final Color GOLD = new Color(210, 170, 83);

    private final JSpinner strength = statInput();
    private final JSpinner dexterity = statInput();
    private final JSpinner intelligence = statInput();
    private final JSpinner faith = statInput();
    private final JLabel weaponValue = resultValue("—");
    private final JLabel buffValue = resultValue("—");
    private final JLabel damageValue = resultValue("Ingresa tus atributos y calcula");
    private final List<Weapon> weapons;
    private final List<Buff> buffs;

    public CalculatorWindow() {
        super("Dark Souls III — Calculadora de daño");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(560, 530));
        setSize(620, 570);
        setLocationRelativeTo(null);

        try {
            CatalogLoader catalog = new CatalogLoader();
            weapons = catalog.loadWeapons();
            buffs = catalog.loadBuffs();
        } catch (IOException | RuntimeException exception) {
            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo cargar el catalogo de armas y anillos.\n" + exception.getMessage(),
                    "Error al iniciar",
                    JOptionPane.ERROR_MESSAGE);
            throw new IllegalStateException("No se pudo iniciar la calculadora.", exception);
        }

        getContentPane().setBackground(BACKGROUND);
        setLayout(new BorderLayout(0, 20));
        add(createHeader(), BorderLayout.NORTH);
        add(createContent(), BorderLayout.CENTER);
        add(createFooter(), BorderLayout.SOUTH);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout(0, 8));
        header.setBackground(BACKGROUND);
        header.setBorder(BorderFactory.createEmptyBorder(28, 32, 0, 32));

        JLabel title = new JLabel("Calculadora de daño", SwingConstants.CENTER);
        title.setForeground(GOLD);
        title.setFont(new Font(Font.SERIF, Font.BOLD, 28));
        JLabel subtitle = new JLabel("Encuentra la mejor arma para tu personaje", SwingConstants.CENTER);
        subtitle.setForeground(MUTED);
        subtitle.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        header.add(title, BorderLayout.NORTH);
        header.add(subtitle, BorderLayout.SOUTH);
        return header;
    }

    private JPanel createContent() {
        JPanel content = new JPanel(new GridBagLayout());
        content.setBackground(BACKGROUND);
        content.setBorder(BorderFactory.createEmptyBorder(10, 48, 0, 48));

        JPanel statsPanel = new JPanel(new GridBagLayout());
        statsPanel.setBackground(SURFACE);
        statsPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(65, 69, 72)),
                BorderFactory.createEmptyBorder(18, 22, 18, 22)));

        GridBagConstraints statConstraints = constraints();
        statConstraints.insets = new Insets(6, 4, 6, 12);
        addStat(statsPanel, statConstraints, 0, "Fuerza", strength);
        addStat(statsPanel, statConstraints, 1, "Destreza", dexterity);
        addStat(statsPanel, statConstraints, 2, "Inteligencia", intelligence);
        addStat(statsPanel, statConstraints, 3, "Fe", faith);

        JButton calculate = new JButton("CALCULAR MEJOR COMBINACIÓN");
        calculate.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        calculate.setForeground(new Color(30, 29, 25));
        calculate.setBackground(GOLD);
        calculate.setFocusPainted(false);
        calculate.setBorder(BorderFactory.createEmptyBorder(13, 16, 13, 16));
        calculate.addActionListener(event -> calculateBest());

        JPanel resultsPanel = new JPanel(new GridBagLayout());
        resultsPanel.setBackground(SURFACE);
        resultsPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(65, 69, 72)),
                BorderFactory.createEmptyBorder(17, 22, 17, 22)));
        GridBagConstraints resultConstraints = constraints();
        resultConstraints.insets = new Insets(5, 0, 5, 0);
        addResult(resultsPanel, resultConstraints, 0, "ARMA", weaponValue);
        addResult(resultsPanel, resultConstraints, 1, "ANILLO / BUFF", buffValue);
        addResult(resultsPanel, resultConstraints, 2, "DAÑO ESTIMADO", damageValue);

        GridBagConstraints outer = constraints();
        outer.fill = GridBagConstraints.HORIZONTAL;
        outer.weightx = 1;
        outer.gridx = 0;
        outer.gridy = 0;
        outer.insets = new Insets(0, 0, 14, 0);
        content.add(statsPanel, outer);
        outer.gridy++;
        content.add(calculate, outer);
        outer.gridy++;
        outer.insets = new Insets(18, 0, 0, 0);
        content.add(resultsPanel, outer);
        return content;
    }

    private JPanel createFooter() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(BACKGROUND);
        footer.setBorder(BorderFactory.createEmptyBorder(0, 30, 18, 30));
        JLabel note = new JLabel(
                "Estimación simplificada; no incluye curvas completas de scaling, mejoras ni resistencias.",
                SwingConstants.CENTER);
        note.setForeground(MUTED);
        note.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
        footer.add(note, BorderLayout.CENTER);
        return footer;
    }

    private void addStat(JPanel panel, GridBagConstraints constraints, int row, String label, JSpinner input) {
        constraints.gridx = 0;
        constraints.gridy = row;
        constraints.weightx = 1;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        JLabel name = new JLabel(label);
        name.setForeground(TEXT);
        name.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        panel.add(name, constraints);
        constraints.gridx = 1;
        constraints.weightx = 0;
        panel.add(input, constraints);
    }

    private void addResult(
            JPanel panel,
            GridBagConstraints constraints,
            int row,
            String label,
            JLabel value) {
        constraints.gridx = 0;
        constraints.gridy = row;
        constraints.weightx = 1;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        JLabel name = new JLabel(label);
        name.setForeground(MUTED);
        name.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 11));
        panel.add(name, constraints);
        constraints.gridx = 1;
        constraints.weightx = 0;
        panel.add(value, constraints);
    }

    private void calculateBest() {
        try {
            CharacterStats stats = new CharacterStats(
                    (int) strength.getValue(),
                    (int) dexterity.getValue(),
                    (int) intelligence.getValue(),
                    (int) faith.getValue());
            DamageCalculator.Result result =
                    new DamageCalculator().calculateBest(weapons, buffs, stats);
            weaponValue.setText(result.weapon().name());
            buffValue.setText(result.buff().name());
            damageValue.setText(String.format(Locale.US, "%.2f", result.estimatedDamage()));
        } catch (IllegalArgumentException exception) {
            JOptionPane.showMessageDialog(
                    this,
                    exception.getMessage(),
                    "No se pudo calcular",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private static JSpinner statInput() {
        JSpinner spinner = new JSpinner(new SpinnerNumberModel(40, 1, 99, 1));
        spinner.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        spinner.setPreferredSize(new Dimension(90, 32));
        return spinner;
    }

    private static JLabel resultValue(String initialText) {
        JLabel value = new JLabel(initialText, SwingConstants.RIGHT);
        value.setForeground(TEXT);
        value.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        return value;
    }

    private static GridBagConstraints constraints() {
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.anchor = GridBagConstraints.WEST;
        return constraints;
    }
}
