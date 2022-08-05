package io.improbable.defense;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import com.opencsv.exceptions.CsvValidationException;

import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class CommunicationLayout {

    CSVReader csvReader;
    Map<String, Set<String>> connectionOracle = new HashMap<>();
    Integer connectionSize;

    public void buildConnections() throws CsvValidationException, IOException {
        String[] unit;
        while ((unit = csvReader.readNext()) != null){
            connectionOracle.putIfAbsent(unit[0].trim(), new HashSet<>());
            for (int i = 1; i < unit.length; i++) {
                connectionOracle.computeIfAbsent(unit[0].trim(), k -> new HashSet<>())
                        .add(unit[i].trim());
            }
        }
//        System.out.println(connectionOracle);
    }

    public int getLargestCommunicationNetwork(){
        Set<String> connectionSearched = new HashSet<>();
        List<Integer> connectionSizes = new ArrayList<>();
        connectionSize = 1;

        if(connectionOracle.size() == 0)
            return 0;
        connectionOracle.forEach((unit, connectedUnit) -> {
            if(unit.length() > 20)
                throw new RuntimeException(unit + " is greater than 20 characters long. Please review your csv file");
            if (!connectionSearched.contains(unit)) {
                searchForConnections(unit, connectionSearched);
                connectionSizes.add(connectionSize);
                connectionSize = 1;
            }
        });
        return connectionSizes.stream().max(Integer::compareTo).get();
    }

    private void searchForConnections(String unit, Set<String> connectionSearched){
        connectionSearched.add(unit);
        for (String connectedUnit :
                connectionOracle.get(unit)) {
            if (!connectionSearched.contains(connectedUnit)){
                if (!connectedUnit.startsWith("SAT"))
                        connectionSize += 1;
                searchForConnections(connectedUnit, connectionSearched);
            }
        }
    }

    public CommunicationLayout(FileReader layout) throws IOException, CsvException {
        csvReader = new CSVReader(layout);
//        csvReader.readAll().forEach(description -> {
//            for (String unit :
//                    description) {
//                System.out.print(unit);
//            }
//            System.out.println();
//        });
    }
}
