package com.courier.util;

public class ActiveDispatchException extends Exception {
@Override
public String toString() {
	System.out.println("Cannot remove parcels that has active dispatches/tracking records!");
	return null;
}
}
