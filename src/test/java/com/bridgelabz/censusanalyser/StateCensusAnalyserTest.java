package com.bridgelabz.censusanalyser;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StateCensusAnalyserTest {

    private static final String CENSUS_CSV_FILE_PATH = "src/test/resources/IndiaStateCensusData.csv";
    private static final String WRONG_CENSUS_CSV_FILE_PATH = "src/test/resources/WrongIndiaStateCensusData.csv";
    private static final String WRONG_CENSUS_FILE_TYPE_PATH = "src/test/resources/IndiaStateCensusDataWrongExtension.txt";
    private static final String WRONG_CENSUS_DELIMITER_PATH = "src/test/resources/IndiaStateCensusDataWrongDelimiter.csv";
    private static final String WRONG_CENSUS_HEADER_PATH = "src/test/resources/IndiaStateCensusDataMissingHeader.csv";

    @Test
    public void givenIndianCensusCSVFile_ReturnsCorrectRecords() {
        try {
            StateCensusAnalyser analyser = new StateCensusAnalyser();
            int numOfRecords = analyser.loadStateCensusData(CENSUS_CSV_FILE_PATH);
            assertEquals(6, numOfRecords);
        } catch (CensusAnalyserException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void givenIndiaCensusData_WithWrongFile_ShouldThrowException() {
        try {
            StateCensusAnalyser analyser = new StateCensusAnalyser();
            analyser.loadStateCensusData(WRONG_CENSUS_CSV_FILE_PATH);
        } catch (CensusAnalyserException e) {
            assertEquals(CensusAnalyserException.ExceptionType.CENSUS_FILE_PROBLEM, e.type);
        }
    }

    @Test
    public void givenIndiaCensusData_WithWrongFileType_ShouldThrowException() {
        try {
            StateCensusAnalyser analyser = new StateCensusAnalyser();
            analyser.loadStateCensusData(WRONG_CENSUS_FILE_TYPE_PATH);
        } catch (CensusAnalyserException e) {
            assertEquals(CensusAnalyserException.ExceptionType.INCORRECT_TYPE_ISSUE, e.type);
        }
    }

    @Test
    public void givenIndiaCensusData_WithWrongDelimiter_ShouldThrowException() {
        try {
            StateCensusAnalyser analyser = new StateCensusAnalyser();
            analyser.loadStateCensusData(WRONG_CENSUS_DELIMITER_PATH);
        } catch (CensusAnalyserException e) {
            assertEquals(CensusAnalyserException.ExceptionType.DELIMITER_ISSUE, e.type);
        }
    }

    @Test
    public void givenIndiaCensusData_WithWrongHeader_ShouldThrowException() {
        try {
            StateCensusAnalyser analyser = new StateCensusAnalyser();
            analyser.loadStateCensusData(WRONG_CENSUS_HEADER_PATH);
        } catch (CensusAnalyserException e) {
            assertEquals(CensusAnalyserException.ExceptionType.HEADER_ISSUE, e.type);
        }
    }
}
