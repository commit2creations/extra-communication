package io.improbable.defense;

import com.opencsv.exceptions.CsvException;

import java.io.FileReader;
import java.io.IOException;

public class Main {

    public static void main(String [] args) throws IOException, CsvException {
        CommunicationLayout communicationLayout = new CommunicationLayout(new FileReader("src/main/resources/SampleLayout.csv"));
        communicationLayout.buildConnections();
        System.out.println(communicationLayout.getLargestCommunicationNetwork());
    }
}
