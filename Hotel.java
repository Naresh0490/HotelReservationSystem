package com.bridge;

import java.time.LocalDate;
import java.time.DayOfWeek;
import java.util.List;


public class Hotel 
{
	private String name;
	private int weekdayRate;
	private int weekendRate;
	private int rewardWeekDayRate;
	private int rewarsWeekendRate;
	private int rating;
	public Hotel(String name, int weekdayRate, int weekendRate, int rewardWeekDayRate, int rewarsWeekendRate,
			int rating) {
		super();
		this.name = name;
		this.weekdayRate = weekdayRate;
		this.weekendRate = weekendRate;
		this.rewardWeekDayRate = rewardWeekDayRate;
		this.rewarsWeekendRate = rewarsWeekendRate;
		this.rating = rating;
	}
	public String getName()
	{
		return name;
	}
	public int getRating()
	{
		return rating;
	}
	public int calculateTotalRate(List<LocalDate> dates,boolean rewardCustomer)
	{
		int total=0;
		for(LocalDate date:dates)
		{
			DayOfWeek day = date.getDayOfWeek();
			boolean weekend=(day==DayOfWeek.SATURDAY || day==DayOfWeek.SUNDAY);
			if(rewardCustomer)
			{
				if(weekend)
				{
					total+=rewarsWeekendRate;
				}
				else
				{
					total+=rewardWeekDayRate;
				}
			}
			else
			{
				if(weekend)
				{
					total+=weekendRate;
				}
				else
				{
					total+=weekdayRate;
				}
			}
			
		}
		return total;
	}
	public String toString()
	{
		return name+" Rating: "+rating;
	}
	
	
		
	
}
