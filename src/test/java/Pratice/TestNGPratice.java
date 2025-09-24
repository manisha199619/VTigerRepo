package Pratice;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class TestNGPratice {

@Test(priority=2)
	public void createUser()
	{
	System.out.println("user created");
	}
@Test(priority=1,dependsOnMethods= {"deleteUser","createUser"})
public void modifyUser() {
	System.out.println("user modified");
}
@Test(priority=3,invocationCount=1)
public void deleteUser()
{
	System.out.println("user deleted");
}
}
