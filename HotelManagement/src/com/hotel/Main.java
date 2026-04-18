package com.hotel;

import java.util.ArrayList;
import java.util.Scanner;







class Main
{
	static ArrayList<Room>rooms=new ArrayList<>();
	static ArrayList<Booking>bookings=new ArrayList<>();
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);

        rooms.add(new Room(101, "Deluxe"));
        rooms.add(new Room(102, "Express"));
        rooms.add(new Room(103, "Luxury"));
        
        bookings.add(new Booking(new Room(104, "Deluxe"), "Ajay"));

        while (true) {
            System.out.println("\n===== HOTEL SYSTEM =====");
            System.out.println("1. Add New Room");
            System.out.println("2. View Rooms");
            System.out.println("3. Book Room");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Show Booking");
            System.out.println("6. Exit");
            
            
           
            System.out.print("Enter your choice: \t");
            System.out.println();
            int choice=sc.nextInt();
            sc.nextLine();
          
            switch (choice) {
			case 2: {
				viewRoom();
				break;
				
			}
			case 3:
			{
			
				bookRoom(sc);
				break;
			}
			
			case 6:
			{
				System.out.println("thanks for visiting");
				System.exit(0);
			}
			case 1:
			{
				addRoom(sc);
				break;
			}
			case 4:
			{
				cancelBooking(sc);
				break;
			}
			case 5:
			{
				showBooking();
				break;
			}
				
			default:
				System.out.println("invalid input");
			}
        }

		

	}
	
	static void viewRoom()
	{
		System.out.println("============DISPLAY ALL ROOMS============");
		for(Room r:rooms)
		{
			System.out.println("-----------------------------------------------------------------------------------");
			System.out.println(" room number :"+r.getroomNo()+"\n roomtype :"+r.getroomType()+"\n status :"+r.getisAvailable());
		
		}
	}
	
	static void bookRoom(Scanner sc)
	{
		System.out.println("============BOOK ROOM============");
		System.out.println("Enter RoomNo you Want :");
		int userRoomNo=sc.nextInt();
		sc.nextLine();
		boolean found=false;
		for(Room r:rooms)
		{
		
			if(userRoomNo==r.getroomNo())
			{
				found=true;
				if(r.getisAvailable())
				{
					System.out.println("Enter User Name :");
					String userName=sc.nextLine();
					bookings.add(new Booking(r, userName));
					r.setisAvailable(false);
					System.out.println("room added successfully");
					return ;
				}
				else 
					{
						System.out.println("Already booked");
						return ;
					}
			}
			
			}
		if (!found) {
			System.out.println("invalid room number");
			return;
			
		}
		
		
	}
	static void addRoom(Scanner sc)
	{
		System.out.println("============ADD ROOM============");
		System.out.println("Enter roomNo :");
		int num=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter roomType :");
		String type=sc.nextLine();
		rooms.add(new Room(num, type));
		System.out.println("Room Added Successfully");
	}
	static void cancelBooking(Scanner sc)
	{
		System.out.println("============CANCEL BOOKING============");
		System.out.println("Enter the roomNO :");
		int roomNo=sc.nextInt();
		for(Booking b:bookings)
		{
			if(b.getRoom().getroomNo()==roomNo)
			{
				b.getRoom().setisAvailable(true);
				bookings.remove(b);
				System.out.println("Booking canceled successfully");
				return;
			}
		}
		System.out.println("no booking found for this room");
	}
	static void showBooking()
	{
		System.out.println("==========DISPLAY BOOKINGS============");
		for(Booking b:bookings)
		{
			System.out.println("-----------------------------------------------------------------------------------");
			System.out.println("customer Name :"+b.getCustomerName()+"\nRoom No :"+b.getRoom().getroomNo()+"\nRoom Type :"+b.getRoom().getroomType());
			
		}
	}
	
	
}