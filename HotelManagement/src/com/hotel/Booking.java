package com.hotel;
class Booking
{
	
	private Room room;
	private String customerName;
	
	public Booking(Room room,String customerName)
	{
		this.room=room;
		this.customerName=customerName;
	}

	public Room getRoom() {
		return room;
	}

	public String getCustomerName() {
		return customerName;
	}
	
	
}