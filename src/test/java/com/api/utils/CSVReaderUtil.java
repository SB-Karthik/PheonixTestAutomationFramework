package com.api.utils;

import com.demo.csv.UserBean;
import com.opencsv.CSVReader;
import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import com.opencsv.exceptions.CsvException;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;

public class CSVReaderUtil {

    private CSVReaderUtil(){

    }
    public static void loadCSV(String pathCSVFile) {

        InputStream input = Thread.currentThread().getContextClassLoader().getResourceAsStream(pathCSVFile);
        if (input == null){
            System.out.println("CSV file not found");
        }
        else {
            InputStreamReader isr = new InputStreamReader(input);
            CSVReader csvReader = new CSVReader(isr);

            CsvToBean<UserBean> csvToBean = new CsvToBeanBuilder<UserBean>(csvReader)
                    .withType(UserBean.class)
                    .withIgnoreEmptyLine(true)
                    .build();

            List<UserBean> userList = csvToBean.parse();
            System.out.println(userList);
        }
    }
}
