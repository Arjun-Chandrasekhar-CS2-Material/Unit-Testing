package main;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import java.util.stream.*;
import java.io.*;
import java.lang.reflect.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

class MainTest {


	@Test
	void testAverage1() throws Exception
	{
		assertEquals(Main.average1(new int[]{}), 0);
	}

	@Test
	void testAverage2() throws Exception
	{
		assertEquals(Main.average2(new int[]{}), 0);
	}

	@Test
	void testAverage3() throws Exception
	{
		assertEquals(Main.average3(new int[]{}), 0);
	}

	@Test
	void testAverage4() throws Exception
	{
		assertEquals(Main.average4(new int[]{}), 0);
	}

	@Test
	void testAverage5() throws Exception
	{
		assertEquals(Main.average5(new int[]{}), 0);
	}

	@Test
	void testIsPrime1() throws Exception
	{
		assertTrue(Main.isPrime1(3));
		assertFalse(Main.isPrime1(6));
	}

	@Test
	void testIsPrime2() throws Exception
	{
		assertTrue(Main.isPrime2(3));
		assertFalse(Main.isPrime2(6));
	}

}
