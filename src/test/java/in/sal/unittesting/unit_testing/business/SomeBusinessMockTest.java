package in.sal.unittesting.unit_testing.business;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import in.sal.unittesting.unit_testing.data.SomeDataBusiness;


class SomeBusinessMockTest
{
	@InjectMocks
	SomeBusinessImpl business=new SomeBusinessImpl();
	@Mock
	SomeDataBusiness dataServiceMock = mock(SomeDataBusiness.class);
	
	
	
	@Test
	void calculateSumUsingSomeDataBusiness_basic()
	{
		
		when(dataServiceMock.retrieveAllData()).thenReturn(new int[] {1,2,3});
		business.setSomeDataBusiness(dataServiceMock);
		assertEquals(6, business.calculateSumUsingSomeDataBusiness());
	}
	@Test
	void calculateSumUsingSomeDataBusiness_empty()
	{
		when(dataServiceMock.retrieveAllData()).thenReturn(new int[] {});
		business.setSomeDataBusiness(dataServiceMock);
		int acutualResult=business.calculateSumUsingSomeDataBusiness();
		int exceptedResult=0;
		
		assertEquals(exceptedResult, acutualResult);
	}
	@Test
	void calculateSumUsingSomeDataBusiness_oneValue()
	{
		when(dataServiceMock.retrieveAllData()).thenReturn(new int[] {3});
		business.setSomeDataBusiness(dataServiceMock);
		int acutualResult=business.calculateSumUsingSomeDataBusiness();
		int exceptedResult=3;
		
		assertEquals(exceptedResult, acutualResult);
	}

}
