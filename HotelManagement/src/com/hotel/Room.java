package com.hotel;
class Room
{
	private int roomNo;
	private String roomType;
	private boolean isAvailable;
	
	public Room(int roomNo,String roomType)
	{
		this.roomNo=roomNo;
		this.roomType=roomType;
		this.isAvailable=true;
	}
	
	public int getroomNo()
	{
		return roomNo;
	}
	
	public String getroomType()
	{
		return roomType;
	}
	
	public boolean getisAvailable() {
		return isAvailable;
	}
	
	public void setisAvailable(boolean isAvailable)
	{
		this.isAvailable=isAvailable;
	}
}