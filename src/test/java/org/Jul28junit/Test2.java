package org.Jul28junit;

import org.junit.Assert;
import org.junit.Test;

public class Test2 {
	
	@Test
	public void tc_01() {
		System.out.println("Test1");

	}
	@Test
	public void tc_03() {
		Assert.assertTrue(false);
		System.out.println("Test3");

	}
	@Test
	public void tc_02() {
		System.out.println("Test2");

	}
}
