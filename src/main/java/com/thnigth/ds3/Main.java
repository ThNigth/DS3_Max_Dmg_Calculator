package com.thnigth.ds3;

import javax.swing.SwingUtilities;
import java.awt.GraphicsEnvironment;
import java.util.Locale;
import java.util.Scanner;

public final class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        if (args.length > 0 && "--cli".equals(args[0])) {
            runCli();
            return;
        }
        if (GraphicsEnvironment.isHeadless()) {
            System.err.println("No hay entorno grafico disponible. Ejecuta con --cli para usar la consola.");
            System.exit(1);
        }

        SwingUtilities.invokeLater(() -> new CalculatorWindow().setVisible(true));
    }

    private static void runCli() {
        try (Scanner scanner = new Scanner(System.in)) {
            CatalogLoader catalog = new CatalogLoader();
            CharacterStats stats = readStats(scanner);

            DamageCalculator.Result result = new DamageCalculator().calculateBest(
                    catalog.loadWeapons(),
                    catalog.loadBuffs(),
                    stats);

            System.out.println("\nResultado estimado");
            System.out.println("Arma: " + result.weapon().name());
            System.out.println("Buff/anillo: " + result.buff().name());
            System.out.printf(Locale.US, "Daño estimado: %.2f%n", result.estimatedDamage());
        } catch (IllegalArgumentException | java.io.IOException exception) {
            System.err.println("Error: " + exception.getMessage());
            System.exit(1);
        }
    }

    private static CharacterStats readStats(Scanner scanner) {
        System.out.print("Fuerza: ");
        int strength = readLevel(scanner, "Fuerza");
        System.out.print("Destreza: ");
        int dexterity = readLevel(scanner, "Destreza");
        System.out.print("Inteligencia: ");
        int intelligence = readLevel(scanner, "Inteligencia");
        System.out.print("Fe: ");
        int faith = readLevel(scanner, "Fe");
        return new CharacterStats(strength, dexterity, intelligence, faith);
    }

    private static int readLevel(Scanner scanner, String name) {
        while (true) {
            while (!scanner.hasNextInt()) {
                scanner.next();
                System.out.print(name + " debe ser un numero entero (1-99): ");
            }
            int value = scanner.nextInt();
            if (value >= 1 && value <= 99) {
                return value;
            }
            System.out.print(name + " debe estar entre 1 y 99: ");
        }
    }
}
