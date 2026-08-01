package org.Jul28junit;

import java.util.List;

import org.junit.Test;
import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.RunWith;
import org.junit.runner.notification.Failure;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

//@RunWith(Suite.class)
//@SuiteClasses({Test1.class,Test2.class})

public class RunnerClass {
	
	@Test
	public void run_tests() {
		Result rc = JUnitCore.runClasses(Test1.class, Test2.class);
		int runCount = rc.getRunCount();
		System.out.println(runCount);
		
		System.out.println(rc.getFailureCount());
		System.out.println(rc.getIgnoreCount());
		System.out.println(rc.getRunTime());
		System.out.println(rc.wasSuccessful());
		
		List<Failure> failures = rc.getFailures();
		for (Failure failure : failures) {
			System.out.println(failure);
			
		}
		

	}
	

}
