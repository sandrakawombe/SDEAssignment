package com.ads.gateway.arrayutils;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

/** JUnit TestSuite containing the 2 ArrayFlattener test-cases. */
@Suite
@SuiteDisplayName("ArrayFlattener Test Cases")
@SelectClasses({
        ArrayFlattenerValidInputTest.class,
        ArrayFlattenerNullInputTest.class
})
public class ArrayFlattenerTestCases {
}