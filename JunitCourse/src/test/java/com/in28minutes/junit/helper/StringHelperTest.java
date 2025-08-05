package com.in28minutes.junit.helper;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class StringHelperTest {

	@Test
	void test() {
		StringHelper helper= new StringHelper();
		assertEquals("CD",helper.truncateAInFirst2Positions("AACD"));
		//(expected,actual)
	}

}
