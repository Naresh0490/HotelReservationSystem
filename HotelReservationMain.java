package com.bridge;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class HotelReservationMain {

	public static void main(String[] args) 
	{
		System.out.println("Welcome to Hotel Reservation System");
		HotelReservation reservation = new HotelReservation();
		 Hotel lakewood =new Hotel("Lakewood", 110, 90, 80, 80, 3);

	        Hotel bridgewood =new Hotel("Bridgewood", 150, 50, 110, 50, 4);

	        Hotel ridgewood =new Hotel("Ridgewood", 220, 150, 100, 40, 5);
	        reservation.addHotel(lakewood);
	        reservation.addHotel(bridgewood);
	        reservation.addHotel(ridgewood);
	        List<LocalDate> dates = new ArrayList<>();
	        dates.add(LocalDate.of(2020, 9, 11));
	        dates.add(LocalDate.of(2020, 9, 12));

	        Hotel cheapest = reservation.findCheapestHotel(dates, false);
	        System.out.println("Cheapest Hotel : " + cheapest);

	        Hotel bestRated = reservation.findBestRatedHotel();
	        System.out.println("Best Rated Hotel : " + bestRated);
	        
	}

}
