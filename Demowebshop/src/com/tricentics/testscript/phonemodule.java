package com.tricentics.testscript;

import org.testng.annotations.Test;

import com.tricentics.generic.BaseClass;
import com.tricentics.pom.HomePage;
import com.tricentics.pom.phone;

public class phonemodule extends BaseClass {
	@Test
	public void mobile() {
		
HomePage h = new HomePage(driver);
h.setseachbox();
h.setsearchbtn();


		phone p = new phone(driver);
		p.setphone();
		p.text();
	}
}
