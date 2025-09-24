package Pratice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertionPratice {
	@Test
	public void StrictLevelComparisonHardAssertion()
	{
		String expectedvalue="Raju";
		String actualvalue="Raj";
		Assert.assertEquals(actualvalue, expectedvalue);
		Assert.assertTrue(actualvalue.equals(actualvalue));
		System.out.println("HardAssertion strict level validation expected");
	}
	@Test
	public void ContainLevelComparisonAssertion() {
		String expectedvalue="don";
		String actualvalue="london";
		Assert.assertTrue(actualvalue.contains(expectedvalue));
		Assert.assertEquals(actualvalue.contains(expectedvalue), true);
		System.out.println("Hard assertion contains level validation expected");
		
	}
	

}
