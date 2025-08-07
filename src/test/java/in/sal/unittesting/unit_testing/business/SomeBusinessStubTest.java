package in.sal.unittesting.unit_testing.business;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import in.sal.unittesting.unit_testing.data.SomeDataBusiness;

class SomeDataBusinessStub implements SomeDataBusiness
{

	@Override
	public int[] retrieveAllData() {
		// TODO Auto-generated method stub
		return new int[] {1,2,3};
	}
	
}
class SomeBusinessStubTest
{
	SomeBusinessImpl business=new SomeBusinessImpl();

	@Test
	void calculateSumUsingSomeDataBusiness_basic()
	{
		business.setSomeDataBusiness(new SomeDataBusinessStub());
		int acutualResult=business.calculateSumUsingSomeDataBusiness();
		int exceptedResult=6;
		
		assertEquals(exceptedResult, acutualResult);
	}
	@Test
	void calculateSumUsingSomeDataBusiness_empty()
	{
		business.setSomeDataBusiness(new SomeDataBusinessStub());
		int acutualResult=business.calculateSumUsingSomeDataBusiness();
		int exceptedResult=0;
		
		assertEquals(exceptedResult, acutualResult);
	}
	@Test
	void calculateSumUsingSomeDataBusiness_oneValue()
	{
		business.setSomeDataBusiness(new SomeDataBusinessStub());
		int acutualResult=business.calculateSumUsingSomeDataBusiness();
		int exceptedResult=3;
		
		assertEquals(exceptedResult, acutualResult);
	}

}
