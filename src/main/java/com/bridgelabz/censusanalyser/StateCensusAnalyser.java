package com.bridgelabz.censusanalyser;

import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Iterator;
import java.util.stream.StreamSupport;

public class StateCensusAnalyser {

    public int loadStateCensusData(String csvFilePath) throws CensusAnalyserException {
        if (!csvFilePath.endsWith(".csv")) {
            throw new CensusAnalyserException("Incorrect file type",
                    CensusAnalyserException.ExceptionType.INCORRECT_TYPE_ISSUE);
        }

        try (Reader reader = Files.newBufferedReader(Paths.get(csvFilePath))) {

            BufferedReader bufferedReader = new BufferedReader(new FileReader(csvFilePath));
            String header = bufferedReader.readLine();
            bufferedReader.close();

            if (header != null) {
                if (!header.contains(",")) {
                    throw new CensusAnalyserException("Incorrect delimiter",
                            CensusAnalyserException.ExceptionType.DELIMITER_ISSUE);
                }
                if (!header.equals("State,Population,AreaInSqKm,DensityPerSqKm")) {
                    throw new CensusAnalyserException("Incorrect header",
                            CensusAnalyserException.ExceptionType.HEADER_ISSUE);
                }
            }

            CsvToBeanBuilder<CSVStateCensus> csvToBeanBuilder = new CsvToBeanBuilder<>(reader);
            csvToBeanBuilder.withType(CSVStateCensus.class);
            csvToBeanBuilder.withIgnoreLeadingWhiteSpace(true);
            CsvToBean<CSVStateCensus> csvToBean = csvToBeanBuilder.build();
            Iterator<CSVStateCensus> censusCSVIterator = csvToBean.iterator();

            Iterable<CSVStateCensus> csvIterable = () -> censusCSVIterator;
            int numOfEntries = (int) StreamSupport.stream(csvIterable.spliterator(), false).count();
            return numOfEntries;
        } catch (IOException e) {
            throw new CensusAnalyserException(e.getMessage(),
                    CensusAnalyserException.ExceptionType.CENSUS_FILE_PROBLEM);
        } catch (RuntimeException e) {
            throw new CensusAnalyserException(e.getMessage(), CensusAnalyserException.ExceptionType.UNABLE_TO_PARSE);
        }
    }
}
