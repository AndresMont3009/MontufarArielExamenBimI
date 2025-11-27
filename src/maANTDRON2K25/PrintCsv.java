package maANTDRON2K25;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Simple CSV reader/printer that handles semicolon-delimited files and quoted fields.
 */
public class PrintCsv {
    public static void main(String[] args) {
        // Path to the CSV relative to project root
        Path p = Paths.get("src", "maANTDRON2K25", "MontufarAriel.CSV");
        try {
            List<List<String>> rows = readCsv(p.toString(), ';');
            // Remove BOM from first field if present
            if (!rows.isEmpty() && !rows.get(0).isEmpty()) {
                String first = rows.get(0).get(0);
                if (first != null && first.length() > 0 && first.charAt(0) == '\uFEFF') {
                    rows.get(0).set(0, first.substring(1));
                }
            }
            // Print rows to console using explicit for loops (fila x columna)
            for (int i = 0; i < rows.size(); i++) {
                List<String> row = rows.get(i);
                for (int j = 0; j < row.size(); j++) {
                    System.out.print(row.get(j));
                    if (j < row.size() - 1) System.out.print(" | ");
                }
                System.out.println();

                try {
                    maSistema.playAnimation();
                } catch (InterruptedException ie) {
                    // restore interrupted status and continue
                    Thread.currentThread().interrupt();
                    System.err.println("Animación interrumpida: " + ie.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Error leyendo CSV: " + e.getMessage());
        }
    }

    // Very small CSV parser for semicolon-delimited CSV with simple quoted fields
    private static List<List<String>> readCsv(String filePath, char delimiter) throws IOException {
        List<List<String>> result = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                result.add(parseLine(line, delimiter));
            }
        }
        return result;
    }

    // Parse a single line; handles fields quoted with double quotes, and quotes inside doubled
    private static List<String> parseLine(String line, char delimiter) {
        List<String> fields = new ArrayList<>();
        StringBuilder cur = new StringBuilder();
        boolean inQuotes = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (inQuotes) {
                if (c == '"') {
                    // check for doubled quotes
                    if (i + 1 < line.length() && line.charAt(i + 1) == '"') {
                        cur.append('"');
                        i++; // skip next quote
                    } else {
                        inQuotes = false;
                    }
                } else {
                    cur.append(c);
                }
            } else {
                if (c == '"') {
                    inQuotes = true;
                } else if (c == delimiter) {
                    fields.add(cur.toString());
                    cur.setLength(0);
                } else {
                    cur.append(c);
                }
            }
        }
        // add last field
        fields.add(cur.toString());
        return fields;
    }
}
