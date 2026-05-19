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
        return this.loadCSVData(csvFilePath, CSVStateCensus.class, "State,Population,AreaInSqKm,DensityPerSqKm");
    }

    public int loadStateCodeData(String csvFilePath) throws CensusAnalyserException {
        return this.loadCSVData(csvFilePath, CSVStates.class, "SrNo,StateName,TIN,StateCode");
    }

    private <E> int loadCSVData(String csvFilePath, Class<E> csvClass, String expectedHeader) throws CensusAnalyserException {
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
                if (!header.equals(expectedHeader)) {
                    throw new CensusAnalyserException("Incorrect header",
                            CensusAnalyserException.ExceptionType.HEADER_ISSUE);
                }
            }

            CsvToBeanBuilder<E> csvToBeanBuilder = new CsvToBeanBuilder<>(reader);
            csvToBeanBuilder.withType(csvClass);
            csvToBeanBuilder.withIgnoreLeadingWhiteSpace(true);
            CsvToBean<E> csvToBean = csvToBeanBuilder.build();
            Iterator<E> censusCSVIterator = csvToBean.iterator();

            Iterable<E> csvIterable = () -> censusCSVIterator;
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
