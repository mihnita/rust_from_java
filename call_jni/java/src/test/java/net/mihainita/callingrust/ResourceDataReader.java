package net.mihainita.callingrust;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Collectors;

class ResourceDataReader {

    public final static List<String> LINES = readTestLines();

    private static List<String> readTestLines() {
        try (InputStream rdr = ResourceDataReader.class.getResourceAsStream("/pg2600.txt");
                InputStreamReader isr = new InputStreamReader(rdr, StandardCharsets.UTF_8);
                BufferedReader br = new BufferedReader(isr)) {
            return br.lines().collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
            return List.of();
        }
    }

    static void testDumpLines() {
        System.out.println("==================");
        for (String line : LINES) {
            System.out.println(line);
        }
        System.out.println("==================");
    }
}
