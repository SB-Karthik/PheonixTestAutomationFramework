package com.demo.csv;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;

import java.io.*;
import java.util.List;

public class ReadCSVFile {
    public static void main(String[] args) throws IOException, CsvException {
        // code to read CSV File in JAVA - IMP

//        File csvFile = new File("src/main/resources/testData/LoginCreds.csv");
//        FileReader fileReader = new FileReader(csvFile);

        InputStream input = Thread.currentThread().getContextClassLoader().getResourceAsStream("testData/LoginCreds.csv");
        if (input == null){
            System.out.println("CSV file Can't find");
        }
        else {
            InputStreamReader isr = new InputStreamReader(input);
            CSVReader csvReader = new CSVReader(isr);
            List<String[]> dataList = csvReader.readAll();

            for (String[] dataArray : dataList) {
                for (String data : dataArray) {
                    System.out.print(data + " ");
                }
                System.out.println("");
            }
        }

    }
}
