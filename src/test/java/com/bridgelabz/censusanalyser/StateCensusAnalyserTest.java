package com.bridgelabz.censusanalyser;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StateCensusAnalyserTest {

    private static final String CENSUS_CSV_FILE_PATH = "src/test/resources/IndiaStateCensusData.csv";
    private static final String WRONG_CENSUS_CSV_FILE_PATH = "src/test/resources/WrongIndiaStateCensusData.csv";
    private static final String WRONG_CENSUS_FILE_TYPE_PATH = "src/test/resources/IndiaStateCensusDataWrongExtension.txt";
    private static final String WRONG_CENSUS_DELIMITER_PATH = "src/test/resources/IndiaStateCensusDataWrongDelimiter.csv";
    private static final String WRONG_CENSUS_HEADER_PATH = "src/test/resources/IndiaStateCensusDataMissingHeader.csv";

    private static final String STATE_CODE_CSV_FILE_PATH = "src/test/resources/IndiaStateCode.csv";
    private static final String WRONG_STATE_CODE_CSV_FILE_PATH = "src/test/resources/WrongIndiaStateCode.csv";
    private static final String WRONG_STATE_CODE_FILE_TYPE_PATH = "src/test/resources/IndiaStateCodeWrongExtension.txt";
    private static final String WRONG_STATE_CODE_DELIMITER_PATH = "src/test/resources/IndiaStateCodeWrongDelimiter.csv";
    private static final String WRONG_STATE_CODE_HEADER_PATH = "src/test/resources/IndiaStateCodeMissingHeader.csv";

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

    @Test
    public void givenIndiaStateCodeCSVFile_ReturnsCorrectRecords() {
        try {
            StateCensusAnalyser analyser = new StateCensusAnalyser();
            int numOfRecords = analyser.loadStateCodeData(STATE_CODE_CSV_FILE_PATH);
            assertEquals(6, numOfRecords);
        } catch (CensusAnalyserException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void givenIndiaStateCodeData_WithWrongFile_ShouldThrowException() {
        try {
            StateCensusAnalyser analyser = new StateCensusAnalyser();
            analyser.loadStateCodeData(WRONG_STATE_CODE_CSV_FILE_PATH);
        } catch (CensusAnalyserException e) {
            assertEquals(CensusAnalyserException.ExceptionType.CENSUS_FILE_PROBLEM, e.type);
        }
    }

    @Test
    public void givenIndiaStateCodeData_WithWrongFileType_ShouldThrowException() {
        try {
            StateCensusAnalyser analyser = new StateCensusAnalyser();
            analyser.loadStateCodeData(WRONG_STATE_CODE_FILE_TYPE_PATH);
        } catch (CensusAnalyserException e) {
            assertEquals(CensusAnalyserException.ExceptionType.INCORRECT_TYPE_ISSUE, e.type);
        }
    }

    @Test
    public void givenIndiaStateCodeData_WithWrongDelimiter_ShouldThrowException() {
        try {
            StateCensusAnalyser analyser = new StateCensusAnalyser();
            analyser.loadStateCodeData(WRONG_STATE_CODE_DELIMITER_PATH);
        } catch (CensusAnalyserException e) {
            assertEquals(CensusAnalyserException.ExceptionType.DELIMITER_ISSUE, e.type);
        }
    }

    @Test
    public void givenIndiaStateCodeData_WithWrongHeader_ShouldThrowException() {
        try {
            StateCensusAnalyser analyser = new StateCensusAnalyser();
            analyser.loadStateCodeData(WRONG_STATE_CODE_HEADER_PATH);
        } catch (CensusAnalyserException e) {
            assertEquals(CensusAnalyserException.ExceptionType.HEADER_ISSUE, e.type);
        }
    }
}
