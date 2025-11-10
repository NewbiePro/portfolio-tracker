package com.portfolio.tracker.common.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class CsvUtils {

    private static final String DELIMITER = ",";

    public static <T> List<T> readCsv(Path csvFilePath,
                                      Function<String[], T> mapper) {

        List<T> results = new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(csvFilePath)) {
            String line;
            // skip header
            br.readLine();
            // read lines
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] fields = line.split(DELIMITER, -1);
                T obj = mapper.apply(fields);
                results.add(obj);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return results;
        }
        return results;
    }
}
