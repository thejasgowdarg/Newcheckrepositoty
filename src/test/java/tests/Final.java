package tests;

import org.testng.annotations.Test;

public class Final {
	
	@Test
	public void Final() {
		
		Car c1=new Car();
		
		c1.model="benz";
		c1.color="red";
		c1.cost=233333;
		c1.milage=12;
		
		c1.Startcar();
		c1.Stopcar();
		
		pug p1=new pug();
		
		p1.name="doll";
		p1.color="green";
		
		p1.superdog();
		
	}

}
