package Pratice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RetryAnalyzer {
int i=0;
@Test(retryAnalyzer = genericutillity.RetryAnalyzerImplimentation.class )
public void demo()
{
	i++;
	System.out.println("Hello");
	if(i<3)//condition given to understand a flaky test is passed before max count,it will stop retry
		Assert.fail();
}
	
	

}
