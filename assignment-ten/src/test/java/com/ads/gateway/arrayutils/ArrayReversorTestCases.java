package com.ads.gateway.arrayutils;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

/** JUnit TestSuite named ArrayReversorTestCases, containing the 2 test-cases. */
@Suite
@SuiteDisplayName("ArrayReversor Test Cases")
@SelectClasses({
        ArrayReversorValidInputTest.class,
        ArrayReversorNullInputTest.class
})
public class ArrayReversorTestCases {
}