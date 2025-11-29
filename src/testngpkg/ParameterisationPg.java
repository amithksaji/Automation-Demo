package testngpkg;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterisationPg {
	@Parameters("v")
	@Test
	public void testMethod(String v) {
		System.out.println("Value= "+v);
	}

}
