package com.thnigth.ds3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public final class CatalogLoader {
    public List<Weapon> loadWeapons() throws IOException {
        return loadRows("catalog/weapons.csv", rows -> new Weapon(
                rows[0],
                Double.parseDouble(rows[1]),
                Integer.parseInt(rows[2]),
                Integer.parseInt(rows[3]),
                Integer.parseInt(rows[4]),
                Integer.parseInt(rows[5]),
                Double.parseDouble(rows[6]),
                Double.parseDouble(rows[7]),
                Double.parseDouble(rows[8]),
                Double.parseDouble(rows[9])));
    }

    public List<Buff> loadBuffs() throws IOException {
        return loadRows("catalog/buffs.csv", rows -> new Buff(
                rows[0],
                Double.parseDouble(rows[1]),
                Integer.parseInt(rows[2]),
                Integer.parseInt(rows[3]),
                Integer.parseInt(rows[4]),
                Integer.parseInt(rows[5])));
    }

    private <T> List<T> loadRows(String resourceName, RowMapper<T> mapper) throws IOException {
        InputStream input = getClass().getClassLoader().getResourceAsStream(resourceName);
        if (input == null) {
            throw new IOException("No se encontro el recurso " + resourceName);
        }

        try (input) {
            List<T> result = new ArrayList<>();
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(input, StandardCharsets.UTF_8))) {
                reader.readLine();
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] values = line.split(",", -1);
                    if (line.isBlank()) {
                        continue;
                    }
                    result.add(mapper.map(values));
                }
            }
            return result;
        }
    }

    @FunctionalInterface
    private interface RowMapper<T> {
        T map(String[] rows);
    }
}
