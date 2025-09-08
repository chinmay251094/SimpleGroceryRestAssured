package com.demo.tests;

import com.demo.base.BaseTest;
import com.demo.calculator.Calculator;
import com.demo.calculator.MathService;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.testng.annotations.Test;

import java.util.concurrent.ConcurrentHashMap;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.testng.AssertJUnit.assertEquals;

public class CalculatorTest extends BaseTest {

    @Mock
    private MathService mathService;

    @InjectMocks
    private Calculator calculator;

    @Test
    public void testAddition(ConcurrentHashMap<String, String> data) {
        int a = Integer.parseInt(data.get("a"));
        int b = Integer.parseInt(data.get("b"));
        int expected = Integer.parseInt(data.get("expected"));

        when(mathService.add(a, b)).thenReturn(expected);
        assertEquals(calculator.add(a, b), expected);
        verify(mathService).add(a, b);
    }

    @Test
    public void testMultiplication(ConcurrentHashMap<String, String> data) {
        int a = Integer.parseInt(data.get("a"));
        int b = Integer.parseInt(data.get("b"));
        int expected = Integer.parseInt(data.get("expected"));

        when(mathService.multiply(a, b)).thenReturn(expected);

        assertEquals(expected, calculator.multiply(a, b));
        verify(mathService).multiply(a, b);
    }
}
