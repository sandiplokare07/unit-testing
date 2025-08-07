package in.sal.unittesting.unit_testing.business;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SomeBusinessTest
{
	SomeBusinessImpl business=new SomeBusinessImpl();

	@Test
	void calculateSum_basic()
	{
		int acutualResult=business.calculateSum(new int[] {1,2,3});
		int exceptedResult=6;
		
		assertEquals(exceptedResult, acutualResult);
	}
	@Test
	void calculateSum_empty()
	{
		int acutualResult=business.calculateSum(new int[] {});
		int exceptedResult=0;
		
		assertEquals(exceptedResult, acutualResult);
	}
	@Test
	void calculateSum_oneValue()
	{
		int acutualResult=business.calculateSum(new int[] {3});
		int exceptedResult=3;
		
		assertEquals(exceptedResult, acutualResult);
	}

}
