package in.sal.unittesting.unit_testing.business;

import in.sal.unittesting.unit_testing.data.SomeDataBusiness;

public class SomeBusinessImpl
{
	private SomeDataBusiness someDataBusiness;
	
	
	public void setSomeDataBusiness(SomeDataBusiness someDataBusiness) {
		this.someDataBusiness = someDataBusiness;
	}
	
	public int calculateSum(int[] data)
	{
		int sum=0;
		for(int value:data)
		{
			sum+=value;
		}
		return sum;
	}
	public int calculateSumUsingSomeDataBusiness()
	{
		int[] data=someDataBusiness.retrieveAllData();
		int sum=0;
		for(int value:data)
		{
			sum+=value;
		}
		return sum;
	}
}
