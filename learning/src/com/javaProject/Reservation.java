package com.javaProject;

import java.io.Serializable;

public class Reservation implements Serializable {

    int id;
    String passengerName;
    String contactNumber;
    String trainName;
    String source;
    String destination;
    String status;
	public Reservation(int id, String passengerName, String contactNumber, String trainName, String source,
			String destination, String status) {
		super();
		this.id = id;
		this.passengerName = passengerName;
		this.contactNumber = contactNumber;
		this.trainName = trainName;
		this.source = source;
		this.destination = destination;
		this.status = status;
	}
	@Override
	public String toString() {
		 return "\nReservation ID : " + id +
                "\nPassenger Name : " + passengerName +
                "\nContact Number : " + contactNumber +
                "\nTrain Name     : " + trainName +
                "\nSource         : " + source +
                "\nDestination    : " + destination +
                "\nStatus         : " + status;
	}

  
}
