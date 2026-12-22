package com.api.utils;

import com.dataproviders.api.bean.UserBean;
import com.opencsv.CSVReader;
import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.List;

public class CSVReaderUtil {

    private CSVReaderUtil(){

    }
    public static Iterator<UserBean> loadCSV(String pathCSVFile) {

        InputStream input = Thread.currentThread().getContextClassLoader().getResourceAsStream(pathCSVFile);

            InputStreamReader isr = new InputStreamReader(input);
            CSVReader csvReader = new CSVReader(isr);

            CsvToBean<UserBean> csvToBean = new CsvToBeanBuilder<UserBean>(csvReader)
                    .withType(UserBean.class)
                    .withIgnoreEmptyLine(true)
                    .build();

            List<UserBean> userList = csvToBean.parse();
            return userList.iterator();
    }
}
