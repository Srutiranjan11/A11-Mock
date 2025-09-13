package testng;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Demo {

	/*
	 * Helper attributes 1. priority => to change the order of execution 2.
	 * dependsOnMethods => to create logical flow 3. invocationcount ==.> executing
	 * same testscript multiple times with same set of data. 4. DataProvider ==.>
	 * executing same testscript multiple times with different set of data.
	 */

	@Test(dataProvider = "getData")
	public void createCity(String subject, String founder) {
//		String subject = "Selenium";
//		String founder = "Jason huggings";
		Reporter.log(subject + " " + founder, true);
	}

	@DataProvider
	public String[][] getData() {
		String[][] arr = new String[10][2];
//		no. of row => no. of execution
//		no. of col => no. of parameters
		arr[0][0] = "Selenium";
		arr[0][1] = "Jason huggings";

		arr[1][0] = "java";
		arr[1][1] = "James Gossling";

		arr[2][0] = "js";
		arr[2][1] = "Eich";

		arr[3][0] = "Sql";
		arr[3][1] = "Boyce";

		arr[4][0] = "Html";
		arr[4][1] = "Berners lee";

		return arr;
	}

	@Test
	public void modifyCity() {
		Reporter.log("1");
		Reporter.log("2");
		Assert.assertTrue(true);
	}

	@Test
	public void deleteCity() {
		Reporter.log("1");
		Reporter.log("2");
		Reporter.log("3");
	}
}
