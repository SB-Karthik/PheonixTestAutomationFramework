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
    public static <T> Iterator<T> loadCSV(String pathCSVFile, Class<T> bean) {

        InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream(pathCSVFile);

            InputStreamReader isr = new InputStreamReader(is);
            CSVReader csvReader = new CSVReader(isr);

            CsvToBean<T> csvToBean = new CsvToBeanBuilder<T>(csvReader)
                    .withType(bean)
                    .withIgnoreEmptyLine(true)
                    .build();

            List<T> list = csvToBean.parse();
            return list.iterator();
    }
}
