package Pratice;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SofAssertionPratice {
	@Test
	public void StrictLevelComparisonOfAssertion()
	{
		String expectedvalue="selenium";
		String actualvalue="selenium";
		SoftAssert s=new SoftAssert();
		s.assertEquals(actualvalue, expectedvalue);
		s.assertFalse(actualvalue.equals(expectedvalue));
		System.out.println("soft assretion strict level validation successful");
		s.assertAll();
		
	}
@Test
public void ContainsLevelComparisonSoftAssertion()
{
	String expectedvalue="ava";
	String actualvalue="java";
	SoftAssert s=new SoftAssert();
	s.assertTrue(actualvalue.contains(expectedvalue));
	System.out.println("soft assertion contains level validation successful");
	s.assertAll();
}

}
