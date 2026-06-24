package com.bridge;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class HotelReservation 
{
	ArrayList<Hotel> hotels= new ArrayList<>();
	public void addHotel(Hotel hotel)
	{
		hotels.add(hotel);
	}
	public Hotel findCheapestHotel(List<LocalDate> dates,boolean rewardCustomer)
	{
		Hotel cheapestHotel=null;
		int minRate=Integer.MAX_VALUE;
		for(Hotel hotel:hotels)
		{
			int totalRate=hotel.calculateTotalRate(dates, rewardCustomer);
			if(totalRate<minRate)
			{
				minRate=totalRate;
				cheapestHotel=hotel;
			}
			else if(totalRate==minRate)
			{
				if(hotel.getRating()>cheapestHotel.getRating())
				{
					cheapestHotel=hotel;
				}
			}
		}
		return cheapestHotel;
		
	}
	public Hotel findBestRatedHotel()
    {
        Hotel bestHotel = hotels.get(0);

        for(Hotel hotel : hotels)
        {
            if(hotel.getRating() > bestHotel.getRating())
            {
                bestHotel = hotel;
            }
        }

        return bestHotel;
    }
}
